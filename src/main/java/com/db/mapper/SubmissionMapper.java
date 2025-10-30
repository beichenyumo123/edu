package com.db.mapper;

import com.db.pojo.Submission;
import com.db.pojo.main.SubmissionView;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SubmissionMapper {
    Integer gradeSubmission(Submission submission);

    @Insert("INSERT INTO submissions(assignment_id, student_id, content, attachment_url) VALUES (#{assignmentId},#{studentId},#{content},#{attachmentUrl})")
    Integer submitAssignment(Submission submission);

    @Select("SELECT submission_id FROM submissions WHERE student_id=#{studentId} AND assignment_id=#{assignmentId}")
    Submission selectSubmissionByStudentAndAssignment(Integer studentId,Integer assignmentId);

    @Select("SELECT * FROM submission_view WHERE submission_view.assignment_id=#{assignmentId}")
    List<SubmissionView> submissionList(Integer assignmentId);

    @Select("SELECT * FROM submission_view WHERE assignment_id=#{assignmentId}")
    SubmissionView selectSubmissionByAssignmentId(Integer assignmentId);

    @Select("SELECT submissions.content FROM submissions WHERE assignment_id=#{assignmentId} AND student_id=#{studentId}")
    Submission findSubmissionContent(Integer assignmentId,Integer studentId);

    @Select("SELECT * FROM submissions WHERE submission_id=#{submissionId}")
    Submission selectSubmissionById(Integer submissionId);
}
