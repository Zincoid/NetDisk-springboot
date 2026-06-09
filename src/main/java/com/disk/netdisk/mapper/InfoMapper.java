package com.disk.netdisk.mapper;

import com.disk.netdisk.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface InfoMapper {
    @Select("select * from user where id = #{id}")
    User userInfo(Integer id);
}
