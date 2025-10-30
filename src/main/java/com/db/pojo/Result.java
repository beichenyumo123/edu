package com.db.pojo;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.Data;

import java.util.List;
import java.util.function.Supplier;

@Data
public class Result<T> {
    private Integer code;
    private String msg;
    private T data;

    public static <T> Result<T> success(T data){
        Result<T> result=new Result<>();
        result.code=200;
        result.setMsg("Success!");
        result.setData(data);
        return result;
    }


    public static <T> Result<T> error(String msg){
        Result<T> result=new Result<>();
        result.setCode(400);
        result.setMsg(msg);
        result.setData(null);
        return result;
    }

    public static <T> Result<PageResult<T>> handlePagination(
            Integer pageNum,
            Integer pageSize,
            Supplier<List<T>> dataProvider) {

        try {
            // 开启分页
            PageHelper.startPage(pageNum, pageSize);
            // 执行查询获取数据
            List<T> dataList = dataProvider.get();
            // 转换为Page对象获取分页信息
            Page<T> page = (Page<T>) dataList;

            // 封装分页结果
            PageResult<T> pageResult = new PageResult<>(
                    page.getTotal(),    // 总条数
                    pageNum,            // 当前页码
                    pageSize,           // 每页条数
                    page.getResult()    // 分页数据
            );

            return Result.success(pageResult);
        } catch (Exception e) {
            return Result.error("分页查询失败: " + e.getMessage());
        }
    }

}
