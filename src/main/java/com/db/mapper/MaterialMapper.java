package com.db.mapper;

import com.db.pojo.Material;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
@Mapper
public interface MaterialMapper {
    @Select("SELECT materials.material_id, materials.title,url FROM materials WHERE chapter_id=#{chapterId}")
    List<Material> getMaterial(Integer chapterId);
}
