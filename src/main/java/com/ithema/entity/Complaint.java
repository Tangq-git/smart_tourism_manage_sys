package com.ithema.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Complaint {

    private Long id;

    private String visitorName;

    private String content;

    private String reply;

    private Integer status;

    private LocalDateTime createTime;

    private LocalDateTime replyTime;

    private Long spotId;

    private String spotName;

    private Long facilityId;

    private String facilityName;

    private String visitorPhone;
}