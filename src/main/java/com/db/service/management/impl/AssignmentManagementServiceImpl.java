package com.db.service.management.impl;

import com.db.mapper.management.AssignmentManagementMapper;
import com.db.pojo.Assignment;
import com.db.pojo.list.AssignmentList;
import com.db.service.management.AssignmentManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.List;
@Service
public class AssignmentManagementServiceImpl implements AssignmentManagementService {
    @Autowired
    private AssignmentManagementMapper assignmentMapper;
    @Override
    public List<AssignmentList> findAll() {
        return assignmentMapper.findAll();
    }

    @Override
    public List<AssignmentList> isPassed(Timestamp time) {
        return assignmentMapper.isPassed(time);
    }

    @Override
    public List<AssignmentList> notPassed(Timestamp time) {
        return assignmentMapper.notPassed(time);
    }

    @Override
    public List<AssignmentList> findByTitle(String title) {
        return assignmentMapper.findByTitle(title);
    }

    @Override
    public Integer insertAssignment(Assignment assignment) {
        return assignmentMapper.insertAssignment(assignment);
    }

    @Override
    public Integer updateAssignment(Assignment assignment) {
        return assignmentMapper.updateAssignment(assignment);
    }

    @Override
    public Integer deleteAssignment(Integer assignmentId) {
        return assignmentMapper.deleteAssignment(assignmentId);
    }
}
