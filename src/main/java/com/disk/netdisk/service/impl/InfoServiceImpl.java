package com.disk.netdisk.service.impl;

import com.disk.netdisk.mapper.InfoMapper;
import com.disk.netdisk.pojo.User;
import com.disk.netdisk.service.InfoService;
import com.disk.netdisk.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InfoServiceImpl implements InfoService {

    @Autowired
    private InfoMapper infoMapper;

    @Override
    public User userInfo(String token) {
        Claims claims = JwtUtil.parseJWT(token);
        Integer id = claims.get("id", Integer.class);
        return infoMapper.userInfo(id);
    }
}
