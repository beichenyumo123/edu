package com.db.pojo.list;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MaterialList {
    private Integer materialId;
    private Integer chapterId;
    private String chapterTitle;
    private String materialType;
    private String title;
    private String url;
}
