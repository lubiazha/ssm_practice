package com.atguigu.java.service.impl;

import com.atguigu.java.mapper.EmployeeMapper;
import com.atguigu.java.pojo.Employee;
import com.atguigu.java.service.EmployeeService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

/**
 * @author duwenbo
 * @description TODO
 * @date 2026-04-0810:12
 */
@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {
    @Resource
    EmployeeMapper EmployeeMapper;

    @Override
    public Integer insertEmployee(Employee employee) {
        if(employee==null){
            return null;
        }
        return EmployeeMapper.insertEmployee(employee);
    }

    @Override
    public Integer deleteEmployeeById(Integer id) {
        if (id == null) {
            return null;
        }
        return EmployeeMapper.deleteEmployeeById(id);
    }

    @Override
    public Integer updateEmployeeNameById(Integer id, Employee employee) {
        if(id==null||employee==null){
            return null;
        }
        return EmployeeMapper.updateEmployeeNameById(id,employee);
    }

    @Override
    public Employee selectEmployeeById(Integer id) {

        return EmployeeMapper.selectEmployeeById(id);
    }

    @Override
    public List<Employee> selectAllEmployee() {
        return EmployeeMapper.selectAllEmployee();
    }

    @Override
    public List<Employee> selectEmployeByDynamicSQL(Map<String, Object> map) {
        return EmployeeMapper.selectEmployeByDynamicSQL(map);
    }

    @Override
    public List<Employee> selectEmployeeByIdForeach(List<Integer> ids) {
        return EmployeeMapper.selectEmployeeByIdForeach(ids);
    }

    @Override
    public List<Employee> selectEmployeeByDidForeach(List<Integer> ids) {
        return EmployeeMapper.selectEmployeeByIdForeach(ids);
    }

    @Override
    public Employee selectEmployeeAndDeptById(Integer id) {
        return EmployeeMapper.selectEmployeeAndDeptById(id);
    }

    @Override
    public List<Employee> selectRmployeeByLimit(Integer start, Integer size) {
        return EmployeeMapper.selectRmployeeByLimit(start,size);
    }

    @Override
    public Integer selectEmployeeCount() {
        return EmployeeMapper.selectEmployeeCount();
    }
}
