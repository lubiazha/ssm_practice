package com.atguigu.java.controller;

import com.atguigu.java.pojo.Employee;
import com.atguigu.java.pojo.Result;
import com.atguigu.java.service.EmployeeService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author duwenbo
 * @description TODO
 * @date 2026-04-0811:17
 */
@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Resource
    EmployeeService EmployeeServiceImpl;

    @PostMapping("/insert")
    public Result insert(@RequestBody Employee employee){
       Integer row=EmployeeServiceImpl.insertEmployee(employee);
       if(row==null){
           return Result.error("参数出错");
       } else if (row>0) {
           return Result.success();
       }else {
           return Result.error("新增失败，无数据受影响");
       }
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id){
        Integer row=EmployeeServiceImpl.deleteEmployeeById(id);
        if(row==null){
            return Result.error("参数出错");
        } else if (row>0) {
            return Result.success();
        }else {
            return Result.error("新增失败，无数据受影响");
        }
    }

    @PutMapping("/update/{id}")
    public Result update(@PathVariable Integer id,@RequestBody Employee employee){
        Integer row=EmployeeServiceImpl.updateEmployeeNameById(id,employee);
        if(row==null){
            return Result.error("参数出错");
        } else if (row>0) {
            return Result.success();
        }else {
            return Result.error("新增失败，无数据受影响");
        }
    }

    @GetMapping("/select/id/{id}")
    public Result selectById(@PathVariable Integer id){
        Employee employee=EmployeeServiceImpl.selectEmployeeAndDeptById(id);
        if(employee==null){
            return Result.noData();
        }else {
            return Result.success(employee);
        }
    }

    @GetMapping("/select/list")
    public Result selectList(@RequestBody List<Integer> ids){
        List<Employee> employeeList=EmployeeServiceImpl.selectEmployeeByIdForeach(ids);
        if(employeeList==null){
            return Result.noData();
        }else {
            return Result.success(employeeList);
        }
    }


}
