package com.db.pojo.list;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AssignmentList {
    private Integer assignmentId;
    private Integer courseId;
    private String courseName;
    private String title;
    private String description;
    private LocalDateTime deadline;
    private String attachmentUrl;
}
