package com.db.pojo.main;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AssignmentView {
    private Integer studentId;
    private Integer courseId;
    private String assignmentTitle;//
    private String assignmentDescription;//
    private Integer assignmentId;
    private String courseName;//
    private Boolean isSubmitted;//
    private LocalDateTime submittedAt;//
    private Integer grade;//
    private String feedback;//
    private LocalDateTime deadline;//
    private String attachmentUrl;//
    private Boolean isExpired;
}
