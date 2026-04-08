package com.atguigu.java.service;

import com.atguigu.java.pojo.Dept;

import java.util.List;

/**
 * @author duwenbo
 * @description TODO
 * @date 2026-04-0810:11
 */
public interface DeptService {
    /**
     * 增加新的部门
     *
     * @param dept
     * @return
     */
    Integer insertDept(Dept dept);

    /**
     * 根据部门id删除部门
     *
     * @param id
     * @return
     */
    Integer deleteDeptById(Integer id);

    /**
     * 根据部门id修改部门名称
     *
     * @param id
     * @param dept
     * @return
     */
    Integer updateDeptNameById(Integer id, Dept dept);

    /**
     * 根据部门id查询部门信息
     *
     * @param id
     * @return
     */
    Dept selectDpetById(Integer id);

    /**
     * 查询所有部门
     * @return
     */
    List<Dept> selectAllDept();

    /**
     * 根据部门id查询部门信息，及部门所有员工信息
     */
    Dept selectDeptAndEmployeeById(Integer id);
}
