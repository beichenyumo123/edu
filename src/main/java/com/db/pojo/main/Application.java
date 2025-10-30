package com.db.pojo.main;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Application {
    private Integer id;
    private Integer applicantId;
    private Boolean isHandled;
    private Boolean isPassed;
    private LocalDateTime applyTime;
}
