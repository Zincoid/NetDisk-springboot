package com.disk.netdisk.service.impl;

import com.disk.netdisk.mapper.FileMapper;
import com.disk.netdisk.pojo.File;
import com.disk.netdisk.pojo.PageBean;
import com.disk.netdisk.pojo.result.Result;
import com.disk.netdisk.service.FileService;
import com.disk.netdisk.utils.WebUtil;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.List;
import java.util.UUID;

@Service
public class FileServiceImpl implements FileService {

    @Autowired
    private FileMapper fileMapper;

    @Value("${application.uploadDir}")
    private String fileRootPath;

    @Override
    public PageBean getFileByPage(Integer currentPage, Integer pageSize, String curDir) {
        Integer loginId = WebUtil.getLoginId();
        String fullDir = fileRootPath + loginId + curDir;
        if (!curDir.equals("/")){
            fullDir+="/";
        }
        PageHelper.startPage(currentPage, pageSize);
        List<File> fileList = fileMapper.filelist(loginId,fullDir);
        Page<File> p = (Page<File>)fileList;
        PageBean pageBean = new PageBean(p.getTotal(),p.getPageSize(),p.getPageNum(),p.getPages(),p.getResult());

        return pageBean;
    }

    @Override
    public Result upload(MultipartFile uploadFile, String curDir) {
        String extention = uploadFile.getOriginalFilename().substring(uploadFile.getOriginalFilename().lastIndexOf("."));
        String newFileName = UUID.randomUUID().toString().replace("-", "") + extention;
        Integer loginId = WebUtil.getLoginId();
        String fullDir = fileRootPath + loginId + curDir;
        if(!curDir.equals("/")){
            fullDir+="/";
        }

        File file = new File();
        file.setFileName(uploadFile.getOriginalFilename());
        file.setFileSize(uploadFile.getSize());
        file.setDirectory(fullDir);
        file.setLocation(fullDir + newFileName);
        file.setOwnerId(loginId);
        file.setIsDir(0);

        java.io.File file_dir = new java.io.File(fullDir);
        if (!file_dir.exists()) {
            //file_dir.mkdir();
            return Result.fail().addMsg("目录不存在");
        }

        try {
            uploadFile.transferTo(new java.io.File(fullDir + newFileName));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        fileMapper.addFile(file);
        return Result.success().addMsg("上传成功");
    }

    @Override
    public Result download(Integer id, HttpServletRequest request, HttpServletResponse response) {
        File file = fileMapper.getFileById(id);
        if (file == null) {
            return Result.fail().addMsg("文件不存在");
        }
        String fileName = file.getFileName();
        String suf = file.getFileName().substring(file.getFileName().lastIndexOf("."));
        FileInputStream fileInputStream = null;
        try {
            fileInputStream = new FileInputStream(new java.io.File(file.getLocation()));
            response.setContentType(request.getSession().getServletContext().getMimeType(suf));//获取文件的mimetype
            response.setHeader("content-disposition","attachment;fileName="+ URLEncoder.encode(fileName,"UTF-8"));
            ServletOutputStream os = response.getOutputStream();
            FileCopyUtils.copy(fileInputStream,os);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return Result.success().addMsg("下载成功");
    }

    @Override
    public Result createDir(String curDir, String dirName) {
        Integer loginId = WebUtil.getLoginId();
        String fullDir = fileRootPath + loginId + curDir;
        if (!curDir.equals("/")){
            fullDir+="/";
        }

        File file = new File();
        file.setFileName(dirName);
        file.setFileSize(0L);
        file.setDirectory(fullDir);
        file.setLocation(fullDir + dirName);
        file.setOwnerId(loginId);
        file.setIsDir(1);

        java.io.File file_dir = new java.io.File(fullDir);
        if(!file_dir.exists() || file_dir.isFile())
            return Result.fail().addMsg("curDir不合法");

        java.io.File new_dir = new java.io.File(fullDir + dirName);
        if (!new_dir.exists()) {
            new_dir.mkdir();
        } else {
            return Result.fail().addMsg("目录已存在");
        }

        fileMapper.addFile(file);
        return Result.success().addMsg("创建成功");
    }

    @Override
    public void deleteAllFiles(Integer id) {
        Integer loginId = id;
        String fullDir = fileRootPath + loginId + "/";
        fileMapper.deleteAllFiles(id);
        deleteFileByDir(new java.io.File(fullDir));
    }

    @Override
    public Result deleteFile(Integer id) {
        File file = fileMapper.getFileById(id);
        String location = file.getLocation();
        //String loc_new = location.substring(location.indexOf("/"));
        //System.out.println(loc_new);
        fileMapper.deleteFile(location);
        deleteFileByDir(new java.io.File(location));
        return Result.success().addMsg("删除成功");
    }

    public static void deleteFileByDir(java.io.File dir){
        java.io.File[] files = dir.listFiles();
        if(files != null && files.length > 0){
            for(java.io.File f : files){
                if(f.isFile()){
                    f.delete();
                } else {
                    deleteFileByDir(f);
                }
            }
        }
        dir.delete();
    }

    @Override
    public PageBean searchFile(String key, String curDir) {
        Integer loginId = WebUtil.getLoginId();
        String fullDir = fileRootPath + loginId + curDir;
        if (!curDir.equals("/")){
            fullDir+="/";
        }
        //PageHelper.startPage(currentPage, pageSize);
        List<File> fileList = fileMapper.searchFile(key,fullDir);
        //Page<File> p = (Page<File>)fileList;
        PageBean pageBean = new PageBean(0L, 0, 0, 0, fileList);
        return pageBean;
    }
}
