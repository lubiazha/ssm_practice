package com.atguigu.java.mapper;

import com.atguigu.java.pojo.Dept;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface DeptMapper {

    /**
     * 增加新的部门
     * @param dept
     */
    int insertDept(Dept dept);

    /**
     * 根据部门id删除部门
     * @param id
     */
    int deleteDeptById(Integer id);

    /**
     * 根据部门id修改部门名称
     * @param id
     * @param dept
     */
    int updateDeptNameById(@Param("id")Integer id,@Param("dept")Dept dept);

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

