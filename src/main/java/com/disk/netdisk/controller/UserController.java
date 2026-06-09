package com.disk.netdisk.controller;


import com.disk.netdisk.pojo.User;
import com.disk.netdisk.pojo.result.Result;
import com.disk.netdisk.service.UserService;
import com.disk.netdisk.utils.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@CrossOrigin
@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public Result register(@RequestBody User user){
        log.info("用户注册: "+user);
        if(userService.register(user)){
            return Result.success().addMsg("注册成功");
        }else{
            return Result.fail().addMsg("注册失败");
        }
    }

    @PostMapping("/login")
    public Result login(@RequestBody User user){
        log.info("用户登录: "+user);
        User u = userService.login(user);
        log.info("找到用户: "+u);
        //登录成功:下发令牌
        if(u != null){
            Map<String, Object> claims = new HashMap<>();
            claims.put("id",u.getId());
            claims.put("name",u.getUsername());
            //claims.put("password",u.getPassword());
            //claims.put("email",u.getEmail());

            String jwt = JwtUtil.generateJwt(claims);
            return Result.success().addMsg("登录成功").addData("token",jwt);
        }
        return Result.fail().addMsg("用户名或密码错误");
    }

    @DeleteMapping("/cancelUser")
    public Result cancelUser(){
        userService.cancelUser();
        return Result.success().addMsg("注销成功");
    }
}
