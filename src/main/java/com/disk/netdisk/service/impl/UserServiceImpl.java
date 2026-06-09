package com.disk.netdisk.service.impl;

import com.disk.netdisk.mapper.UserMapper;
import com.disk.netdisk.pojo.File;
import com.disk.netdisk.pojo.User;
import com.disk.netdisk.pojo.result.Result;
import com.disk.netdisk.service.FileService;
import com.disk.netdisk.service.UserService;
import com.disk.netdisk.utils.WebUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private FileService fileService;

    @Value("${application.uploadDir}")
    private String fileRootPath;

    @Override
    public Boolean register(User user) {
        if(userMapper.getUserByUsername(user.getUsername()) == null){
            userMapper.register(user);
            Integer loginId = userMapper.getUserByUsername(user.getUsername()).getId();
            String fullDir = fileRootPath + loginId + "/";

            java.io.File file_dir = new java.io.File(fullDir);
            if (!file_dir.exists()) {
                file_dir.mkdir();
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public User login(User user) {
        User u = userMapper.login(user);
        return u;
    }

    @Override
    public void cancelUser() {
        Integer uid = WebUtil.getLoginId();
        userMapper.cancelUser(uid);
        fileService.deleteAllFiles(uid);
    }
}
