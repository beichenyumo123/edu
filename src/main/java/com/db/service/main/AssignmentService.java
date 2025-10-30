package com.db.service.main;

import com.db.pojo.Assignment;
import com.db.pojo.Submission;
import com.db.pojo.main.AssignmentView;
import com.db.pojo.main.SubmissionView;

import java.util.List;

public interface AssignmentService {

    List<AssignmentView> findAssignmentList(Integer userId);

    List<Assignment> findAssignmentByTeacher(Integer teacherId);

    List<SubmissionView> submissionList(Integer teacherId);

    Integer addAssignment(Assignment assignment);

    Integer gradeAssignment(Submission submission);

    Integer submitAssignment(Submission submission);

    SubmissionView selectSubmissionByAssignment(Integer assignmentId);

    Assignment findAssignmentById(Integer assignmentId);

    Submission findSubmissionContent(Integer assignmentId,Integer studentId);

    Submission selectSubmissionById(Integer submissionId);
}
