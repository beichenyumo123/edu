package com.db.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Submission {
    private Integer submissionId;
    private Integer assignmentId;
    private Integer studentId;
    private String content;
    private String attachmentUrl;
    private Timestamp submittedAt;
    private Float grade;
    private String feedback;
}
