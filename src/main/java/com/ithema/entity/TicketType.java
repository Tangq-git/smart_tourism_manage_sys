package com.ithema.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class TicketType {

    private Long id;

    private Long spotId;

    private String name;

    private BigDecimal price;

    private BigDecimal originalPrice;

    private Integer totalInventory;

    private Integer remainingInventory;

    private Integer status;

    private Integer sortOrder;

    private Integer version;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}