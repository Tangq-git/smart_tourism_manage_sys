package com.ithema.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Orders {

    private Long id;

    private String orderNo;

    private Long ticketId;

    private String ticketName;

    private Long spotId;

    private String spotName;

    private String visitorName;

    private String visitorPhone;

    private Integer quantity;

    private BigDecimal amount;

    private Integer status;

    private String qrCode;

    private LocalDateTime useTime;

    private LocalDateTime cancelTime;

    private LocalDateTime createTime;

    private LocalDateTime payTime;
}