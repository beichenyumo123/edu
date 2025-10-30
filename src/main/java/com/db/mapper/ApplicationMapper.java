package com.db.mapper;

import com.db.pojo.main.Application;
import com.db.pojo.main.ApplicationView;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;


import java.util.List;

@Mapper
public interface ApplicationMapper {

    @Select("SELECT * FROM application_view")
    List<ApplicationView> getAllApplication();
    @Select("SELECT * FROM application_view WHERE is_handled=#{isHandled}")
    List<ApplicationView> findApplicationByPosition(Boolean isHandled);

    @Insert("INSERT INTO application(applicant_id, is_handled, apply_time) VALUES " +
            "(#{applicantId},#{isHandled},#{applyTime})")
    Integer apply(Application application);

    @Select("SELECT applicant_id FROM application WHERE id=#{id}")
    Integer findApplicant(Integer id);

    @Update("UPDATE application SET is_handled=1,application.is_passed=#{isPassed} WHERE id=#{id}")
    Integer handleApplication(Application application);
}
