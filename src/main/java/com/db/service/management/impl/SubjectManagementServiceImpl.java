package com.db.service.management.impl;

import com.db.mapper.management.SubjectManagementMapper;
import com.db.pojo.Course;
import com.db.pojo.Subject;
import com.db.service.management.SubjectManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class SubjectManagementServiceImpl implements SubjectManagementService {

    @Autowired
    private SubjectManagementMapper subjectMapper;
    @Override
    public List<Subject> findAll() {
        return subjectMapper.findAll();
    }

    @Override
    public List<Subject> findByName(String name) {
        return subjectMapper.findByName(name);
    }

    @Override
    public Integer deleteSubject(Integer subjectId) {
        return subjectMapper.deleteById(subjectId);
    }

    @Override
    public Integer updateSubject(Subject subject) {
        return subjectMapper.updateSubject(subject);
    }

    @Override
    public Integer insert(Subject subject) {
        return subjectMapper.insert(subject);
    }

    @Override
    public Integer insertCourse(Course course)
    {
        return subjectMapper.insertCourse(course);
    }
}
