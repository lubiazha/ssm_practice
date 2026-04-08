package com.atguigu.java.service.impl;

import com.atguigu.java.mapper.DeptMapper;
import com.atguigu.java.pojo.Dept;
import com.atguigu.java.service.DeptService;
import jakarta.annotation.Resource;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * @author duwenbo
 * @description TODO
 * @date 2026-04-0810:12
 */
@Service
@Transactional
public class DeptServiceImpl implements DeptService {

    @Resource
    DeptMapper DeptMapper;

    @Override
    public Integer insertDept(Dept dept) {
        if(dept==null||dept.getDeptId()==null){
            return null;
        }
        int row=DeptMapper.insertDept(dept);
        return row;

    }

    @Override
    public Integer deleteDeptById(Integer id) {
        if(id==null){
            return null;
        }
        int rows=DeptMapper.deleteDeptById(id);
        return rows;
    }

    @Override
    public Integer updateDeptNameById(Integer id, Dept dept) {
        if(id==null||dept==null){
            return null;
        }
        int rows=DeptMapper.updateDeptNameById(id,dept);
        return rows;
    }

    @Override
    public Dept selectDpetById(Integer id) {
        if(id==null){
            return null;
        }
        return DeptMapper.selectDpetById(id);
    }

    @Override
    public List<Dept> selectAllDept() {
        return DeptMapper.selectAllDept();
    }

    @Override
    public Dept selectDeptAndEmployeeById(Integer id) {

        return DeptMapper.selectDeptAndEmployeeById(id);
    }
}
