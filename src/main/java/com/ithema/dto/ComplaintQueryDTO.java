package com.ithema.dto;

import lombok.Data;

@Data
public class ComplaintQueryDTO {

    private Integer pageNum = 1;

    private Integer pageSize = 10;

    private String visitorName;

    private Integer status;
}