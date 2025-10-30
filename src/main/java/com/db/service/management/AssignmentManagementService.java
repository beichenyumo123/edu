package com.db.service.management;

import com.db.pojo.Assignment;
import com.db.pojo.list.AssignmentList;

import java.sql.Timestamp;
import java.util.List;

public interface AssignmentManagementService {

    List<AssignmentList> findAll();
    List<AssignmentList> isPassed(Timestamp time);
    List<AssignmentList> notPassed(Timestamp time);

    List<AssignmentList> findByTitle(String  title);

    Integer insertAssignment(Assignment assignment);
    Integer updateAssignment(Assignment assignment);
    Integer deleteAssignment(Integer assignmentId);

}
