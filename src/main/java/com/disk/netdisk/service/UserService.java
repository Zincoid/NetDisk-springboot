package com.disk.netdisk.service;

import com.disk.netdisk.pojo.User;
import com.disk.netdisk.pojo.result.Result;

public interface UserService {
    Boolean register(User user);

    User login(User user);

    void cancelUser();
}
