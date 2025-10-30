package com.db.mapper;

import com.db.pojo.Favorite;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface FavoriteMapper {
    @Insert("INSERT INTO favorites(user_id, course_id) VALUES (#{userId},#{courseId})")
    Integer collectCourse(Integer userId,Integer courseId);
    @Delete("DELETE FROM favorites WHERE user_id=#{userId} AND course_id=#{courseId}")
    Integer dropCourse(Integer userId,Integer courseId);

    @Select("SELECT * FROM favorites WHERE user_id=#{userId} AND course_id=#{courseId}")
    Favorite selectFavoriteByUserAndCourse(Integer userId,Integer courseId);

}
