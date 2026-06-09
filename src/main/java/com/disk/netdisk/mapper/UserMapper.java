package com.disk.netdisk.mapper;

import com.disk.netdisk.pojo.User;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {

    @Insert("insert into user(username, password, email) value (#{username},#{password},#{email})")
    void register(User user);

    @Select("select * from user where username = #{username} and password = #{password}")
    User login(User user);

    @Select("select * from user where username = #{username}")
    User getUserByUsername(String username);

    @Delete("delete from user where id = #{id}")
    void cancelUser(Integer id);
}
