package com.db.service.management;

import com.db.pojo.Submission;

import java.util.List;

public interface SubmissionManagementService {
    List<Submission> findAll();
    List<Submission> findByStudent();

}
