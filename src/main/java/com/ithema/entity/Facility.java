package com.ithema.entity;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class Facility {

    private Long id;

    private Long categoryId;

    private String name;

    private String location;

    private Integer status;

    private LocalDate maintenanceDate;

    private String remark;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private Long spotId;
}