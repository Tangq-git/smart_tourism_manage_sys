package com.ithema.dto;

import lombok.Data;

@Data
public class FacilityCategoryQueryDTO {

    private Integer pageNum = 1;

    private Integer pageSize = 10;

    private String name;
}