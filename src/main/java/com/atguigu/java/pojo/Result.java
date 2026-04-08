package com.atguigu.java.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * @author duwenbo
 * @description TODO
 * @date 2026-04-0811:21
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result {
    // 状态码：200成功，500失败，404无数据
    private Integer code;
    // 提示信息
    private String msg;
    // 响应数据（增删改可传1/0，查询传具体数据）
    private Object data;

    // 快捷方法：成功（带数据）
    public static Result success(Object data) {
        return new Result(200, "操作成功", data);
    }

    // 快捷方法：成功（无数据，比如删除成功）
    public static Result success() {
        return new Result(200, "操作成功", null);
    }

    // 快捷方法：失败
    public static Result error(String msg) {
        return new Result(500, msg, null);
    }

    // 快捷方法：无数据（查询专用）
    public static Result noData() {
        return new Result(404, "暂无数据", null);
    }
}
