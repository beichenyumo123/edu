package com.db.service.management;

import com.db.pojo.Course;
import com.db.pojo.Subject;

import java.util.List;

public interface SubjectManagementService {
    List<Subject> findAll();
    List<Subject> findByName(String name);

    Integer deleteSubject(Integer subjectId);
    Integer updateSubject(Subject subject);

    Integer insert(Subject subject);

    Integer insertCourse(Course course);
}
