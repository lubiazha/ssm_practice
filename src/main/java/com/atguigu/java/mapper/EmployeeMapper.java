package com.atguigu.java.mapper;

import com.atguigu.java.pojo.Dept;
import com.atguigu.java.pojo.Employee;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface EmployeeMapper {
    /**
     * 增加新的员工
     * @param
     */
    int insertEmployee(Employee employee);

    /**
     * 根据员工id删除员工
     * @param id
     */
    int deleteEmployeeById(Integer id);

    /**
     * 根据员工id修改员工名称
     * @param id
     * @param employee
     */
    int updateEmployeeNameById(@Param("id")Integer id, @Param("employee")Employee employee);

    /**
     * 根据员工id查询员工信息
     *
     * @param id
     * @return
     */
    Employee selectEmployeeById(Integer id);

    /**
     * 查询所有员工
     * @return
     */
    List<Employee> selectAllEmployee();

    /**
     * 使用动态SQL查询员工

     * @return
     */
    List<Employee> selectEmployeByDynamicSQL(Map<String,Object> map);

    /**
     * 使用foreach根据id次性查询多个员工信息
     */
    List<Employee> selectEmployeeByIdForeach(@Param("ids") List<Integer> ids);

    /**
     * 根据多个部门id查询员工
     */
    List<Employee> selectEmployeeByDidForeach(@Param("dids") List<Integer> ids);

    /**
     * 根据员工id查询员工和其部门信息
     */
    Employee selectEmployeeAndDeptById(Integer id);

    /**
     *
     * 分页查询员工
     * @param start
     * @param size
     * @return
     */
    List<Employee> selectRmployeeByLimit(@Param("start") Integer start,@Param("size") Integer size);

    /**
     * 查询员工数量
     * @return
     */
    Integer selectEmployeeCount();
}
