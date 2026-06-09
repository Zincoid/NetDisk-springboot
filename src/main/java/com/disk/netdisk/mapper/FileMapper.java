package com.disk.netdisk.mapper;

import com.disk.netdisk.pojo.File;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface FileMapper {

    @Insert("insert into file(file_name, file_size, directory, location, is_dir, owner_id) " +
            "value (#{fileName}, #{fileSize}, #{directory}, #{location}, #{isDir}, #{ownerId})")
    void addFile(File file);

    @Select("select * from file where owner_id = #{loginId} and directory = #{directory}")
    List<File> filelist(Integer loginId, String directory);

    @Select("select * from file where id = #{id}")
    File getFileById(Integer id);

    @Delete("delete from file where locate(#{location}, location) != 0")
    void deleteFile(String location);

    @Delete("delete from file where owner_id = #{id}")
    void deleteAllFiles(Integer id);

    @Select("select * from file where file_name like concat('%',#{key},'%') and locate(#{location}, location) != 0")
    List<File> searchFile(String key, String location);
}
