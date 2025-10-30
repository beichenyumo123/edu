package com.db.pojo.main;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.sql.Timestamp;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubmissionView {
    private Integer submissionId;
    private Integer assignmentId;
    private String assignmentTitle;
    private Integer studentId;
    private String studentName;
    private String content;
    private String attachmentUrl;
    private Timestamp submittedAt;
    private Float grade;
    private String feedback;
    private Integer teacherId;
}

