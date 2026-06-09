package com.disk.netdisk.controller;

import com.disk.netdisk.pojo.PageBean;
import com.disk.netdisk.pojo.result.Result;
import com.disk.netdisk.service.FileService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.util.Map;

@CrossOrigin
@Slf4j
@RestController
@RequestMapping("/file")
public class FileController {

    @Autowired
    FileService fileService;

    @GetMapping("/{currentPage}/{pageSize}")
    public Result getFileByPage(@PathVariable Integer currentPage,
                                @PathVariable Integer pageSize,
                                @RequestParam(defaultValue = "/") String curDir){
        PageBean pageBean = fileService.getFileByPage(currentPage, pageSize, curDir);
        return Result.success().addMsg("查询成功.").addData("filePage", pageBean);
    }

    @PostMapping("/upload")
    public Result upload(MultipartFile uploadFile, @RequestParam(defaultValue = "/") String curDir){
        return fileService.upload(uploadFile, curDir);
    }

    @GetMapping("/download/{id}")
    public Result download(@PathVariable Integer id, HttpServletRequest request, HttpServletResponse response){
        return fileService.download(id, request, response);
    }

    @PostMapping("/createDir")
    public Result createDir(@RequestBody Map<String, String> map){
        String curDir = map.get("curDir");
        String dirName = map.get("dirName");
        return fileService.createDir(curDir, dirName);
    }

    @DeleteMapping("/{id}")
    public Result deleteFile(@PathVariable Integer id){
        return fileService.deleteFile(id);
    }

    @GetMapping("/searchFile")
    public Result searchFile(String key, String curDir){
        if (key.contains("/") || key.contains("\\")){
            return Result.fail().addMsg("不允许出现斜杠");
        }
        PageBean pageBean = fileService.searchFile(key, curDir);
        return Result.success().addMsg("查询成功.").addData("filePage", pageBean);
    }
}
