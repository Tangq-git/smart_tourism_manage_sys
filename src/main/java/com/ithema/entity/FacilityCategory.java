package com.ithema.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class FacilityCategory {

    private Long id;

    private String name;

    private Integer sortOrder;

    private Integer status;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}