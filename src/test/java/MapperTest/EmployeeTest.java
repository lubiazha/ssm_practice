package MapperTest;

import com.atguigu.java.mapper.DeptMapper;
import com.atguigu.java.mapper.EmployeeMapper;
import com.atguigu.java.pojo.Dept;
import com.atguigu.java.pojo.Employee;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * @author duwenbo
 * @description TODO
 * @date 2026-04-0711:14
 */
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:spring/spring-dao.xml"})
public class EmployeeTest {

    @Autowired
    private EmployeeMapper employeeMapper;

    @Test
    /**
     * 测试新增员工
     */
    public void insertEmployee(){
        Employee employee=new Employee();
        employee.setId(5);
        employee.setEmpName("杜七");
        employee.setAge(19);
        employee.setDid(2);
        employeeMapper.insertEmployee(employee);
    }

    @Test
    /**
     * 测试根据id删除员工
     */
    public void deleteEmployeeById(){
        employeeMapper.deleteEmployeeById(5);
    }

    @Test
    /**
     * 测试根据id修改员工名称
     */
    public void updateDeptNameById(){
        Employee employee=new Employee();
        employee.setId(5);
        employee.setEmpName("杜八");
        employee.setAge(19);
        employee.setDid(2);
        employeeMapper.updateEmployeeNameById(5,employee);
    }

    @Test
    /**
     * 测试根据id查询员工信息
     */
    public void selectEmployeeById(){
        Employee employee=employeeMapper.selectEmployeeById(5);
        System.out.println(employee.toString());
    }

    @Test
    /**
     * 测试查询所有员工
     */
    public void selectAllDept(){
       List<Employee> employeeList=employeeMapper.selectAllEmployee();
        for (Employee employee : employeeList) {
            System.out.println(employee.toString());
        }
    }

    @Test
    /**
     * 动态SQL查询员工
     */
    public void selectEmployeByDynamicSQL(){
        HashMap<String,Object> map=new HashMap<>();
        //map.put("name","杜八");
        map.put("age",14);
        List<Employee> employeeList=employeeMapper.selectEmployeByDynamicSQL(map);
        for (Employee employee : employeeList) {
            System.out.println(employee.toString());
        }
    }

    @Test
    /**
     * 使用foreach来一次性查询多个员工
     */
    public void selectEmployeeByIdForeach(){
        List<Integer> ids=new ArrayList<>();
        ids.add(2);
        ids.add(4);
        ids.add(5);
        List<Employee> employeeList = employeeMapper.selectEmployeeByIdForeach(ids);
        for (Employee employee : employeeList) {
            System.out.println(employee.toString());
        }
    }

    @Test
    /**
     * 使用foreach来通过部门id一次性查询多个员工
     */
    public void selectEmployeeByDidForeach(){
        List<Integer> ids=new ArrayList<>();
        ids.add(1);
        ids.add(3);
        List<Employee> employeeList = employeeMapper.selectEmployeeByDidForeach(ids);
        for (Employee employee : employeeList) {
            System.out.println(employee.toString());
        }
    }

    @Test
    /**
     * 根据id查询员工信息及其所在部门信息
     */
    public void selectEmployeeAndDeptById(){
        Employee employee=employeeMapper.selectEmployeeAndDeptById(5);
        System.out.println(employee.toString());
    }

    @Test
    /**
     *测试分页查询
     */
    public void selectRmployeeByLimit(){
        List<Employee> employeeList=employeeMapper.selectRmployeeByLimit(1,2);
        for (Employee employee : employeeList) {
            System.out.println(employee.toString());
        }
    }

    @Test
    /**
     * 查询员工数量
     */
    public void selectEmployeeCount(){
        System.out.println(employeeMapper.selectEmployeeCount());
    }


}
