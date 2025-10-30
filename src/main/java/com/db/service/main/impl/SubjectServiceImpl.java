package com.db.service.main.impl;

import com.db.mapper.management.SubjectManagementMapper;
import com.db.pojo.Subject;
import com.db.service.main.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectServiceImpl implements SubjectService {

    @Autowired
    private SubjectManagementMapper subjectMapper;
    @Override
    public List<Subject> findAll() {
        return subjectMapper.findAll();
    }
}
