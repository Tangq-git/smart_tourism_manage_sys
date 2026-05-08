package com.ithema.dto;

import lombok.Data;

@Data
public class FacilityQueryDTO {

    private Integer pageNum = 1;

    private Integer pageSize = 10;

    private String name;

    private Long categoryId;

    private Integer status;

    private Long spotId;
}