package com.ithema.dto;

import lombok.Data;

@Data
public class TicketTypeQueryDTO {

    private Integer pageNum = 1;

    private Integer pageSize = 10;

    private String name;

    private Long spotId;
}