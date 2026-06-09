package com.disk.netdisk.service;

import com.disk.netdisk.pojo.PageBean;
import com.disk.netdisk.pojo.result.Result;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface FileService {
    PageBean getFileByPage(Integer currentPage, Integer pageSize, String curDir);

    Result upload(MultipartFile uploadFile, String curDir);

    Result download(Integer id, HttpServletRequest request, HttpServletResponse response);

    Result createDir(String curDir, String dirName);

    void deleteAllFiles(Integer id);

    Result deleteFile(Integer id);

    PageBean searchFile(String key, String curDir);
}
