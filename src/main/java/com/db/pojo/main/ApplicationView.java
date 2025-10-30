package com.db.pojo.main;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class ApplicationView {
    private Integer id;
    private String applicantName;
    private Integer userId;
    private Boolean isHandled;
    private Boolean isPassed;
    private LocalDateTime applyTime;
}
