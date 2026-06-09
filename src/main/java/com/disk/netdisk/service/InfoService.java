package com.disk.netdisk.service;

import com.disk.netdisk.pojo.User;

public interface InfoService {
    User userInfo(String token);
}
