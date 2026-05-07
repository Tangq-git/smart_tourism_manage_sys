package com.ithema.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ScenicSpot {

    private Long id;

    private String name;

    private String region;

    private String coverImg;

    private String images;

    private String intro;

    private String address;

    private BigDecimal longitude;

    private BigDecimal latitude;

    private String openTime;

    private Integer sortOrder;

    private Integer status;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}