package com.db.service.management.impl;

import com.db.pojo.Submission;
import com.db.service.management.SubmissionManagementService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubmissionManagementServiceImpl implements SubmissionManagementService {

    @Override
    public List<Submission> findAll() {
        return List.of();
    }

    @Override
    public List<Submission> findByStudent() {
        return List.of();
    }
}
