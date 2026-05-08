package com.ithema.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SysUser {

    private Long id;

    private String username;

    private String password;

    private String nickname;

    private LocalDateTime createTime;
}