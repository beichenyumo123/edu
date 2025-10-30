package com.db.service.main.impl;

import com.db.mapper.AssignmentMapper;
import com.db.mapper.SubmissionMapper;
import com.db.pojo.Assignment;
import com.db.pojo.Submission;
import com.db.pojo.main.AssignmentView;
import com.db.pojo.main.SubmissionView;
import com.db.service.main.AssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AssignmentServiceImpl implements AssignmentService {

    @Autowired
    private AssignmentMapper assignmentMapper;
    @Autowired
    private SubmissionMapper submissionMapper;
    @Override
    public List<AssignmentView> findAssignmentList(Integer userId) {
        return assignmentMapper.findAssignmentList(userId);
    }

    @Override
    public Submission selectSubmissionById(Integer submissionId)
    {
        return submissionMapper.selectSubmissionById(submissionId);
    }

    @Override
    public List<Assignment> findAssignmentByTeacher(Integer teacherId) {
        return assignmentMapper.findAssignmentByTeacher(teacherId);
    }

    @Override
    public Integer addAssignment(Assignment assignment) {
        return assignmentMapper.addAssignment(assignment);
    }

    @Override
    public Integer gradeAssignment(Submission submission) {
        return submissionMapper.gradeSubmission(submission);
    }

    @Override
    @Transactional
    public Integer submitAssignment(Submission submission) {
        if(submissionMapper.selectSubmissionByStudentAndAssignment(submission.getStudentId(),submission.getAssignmentId())!=null)
        {
            return 1;
        }

        try{
            return submissionMapper.submitAssignment(submission);
        } catch (DuplicateKeyException e) {
            // 捕获唯一索引冲突异常（并发插入时可能触发）
            return 1; // 视为成功（已存在）
        }

    }

    @Override
    public List<SubmissionView> submissionList(Integer assignmentId) {
        return submissionMapper.submissionList(assignmentId);
    }

    @Override
    public SubmissionView selectSubmissionByAssignment(Integer assignmentId) {
        return submissionMapper.selectSubmissionByAssignmentId(assignmentId);
    }

    @Override
    public Assignment findAssignmentById(Integer assignmentId) {
        Assignment assignment=assignmentMapper.findAssignmentById(assignmentId);
        assignment.setIsExpired(assignment.getDeadline().isBefore(LocalDateTime.now()));
        return assignment;
    }

    @Override
    public Submission findSubmissionContent(Integer assignmentId, Integer studentId) {
        return submissionMapper.findSubmissionContent(assignmentId,studentId);
    }
}
