package com.disk.netdisk.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class File {
    private Integer id;
    private String fileName;
    private Long fileSize;
    private String directory;
    private String location;
    private Integer isDir;
    private Integer ownerId;
}
