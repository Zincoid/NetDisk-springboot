package com.disk.netdisk.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.disk.netdisk.pojo.User;
import com.disk.netdisk.pojo.result.Result;
import com.disk.netdisk.service.InfoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@Slf4j
@RestController
public class InfoController {

    @Autowired
    private InfoService infoService;

    @GetMapping("/userInfo")
    public Result userInfo(@RequestHeader("token") String token){
        log.info("获取用户信息: "+token);
        User u = infoService.userInfo(token);
        if(u != null){
            //log.info(JSON.toJSONString(u));
            return Result.success().addMsg("获取用户信息成功.").addData("userInfo", u);
        }else{
            return Result.fail().addMsg("获取用户信息失败.");
        }
    }
}
