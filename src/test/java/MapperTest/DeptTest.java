package MapperTest;

import com.atguigu.java.mapper.DeptMapper;
import com.atguigu.java.pojo.Dept;
import org.apache.ibatis.annotations.Param;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.util.List;

/**
 * @author duwenbo
 * @description TODO
 * @date 2026-04-0711:14
 */
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:spring/spring-dao.xml"})
public class DeptTest {

    @Autowired
    private DeptMapper deptMapper;

    @Test
    /**
     * 测试新增部门
     */
    public void insertDept(){
        Dept dept=new Dept();
        dept.setDeptId(4);
        dept.setDeptName("哈哈部");
        dept.setDeptDescription("hahahahaha");
        deptMapper.insertDept(dept);
    }

    @Test
    /**
     * 测试根据id删除部门
     */
    public void deleteDeptById(){
        deptMapper.deleteDeptById(4);
    }

    @Test
    /**
     * 测试根据id修改部门名称
     */
    public void updateDeptNameById(){
        Dept dept=new Dept();
        dept.setDeptId(4);
        dept.setDeptName("hahahaha");
        dept.setDeptDescription("hahahahaha");
        deptMapper.updateDeptNameById(4,dept);
    }

    @Test
    /**
     * 测试根据id查询部门信息
     */
    public void selectDeptById(){
        Dept dept=deptMapper.selectDpetById(4);
        System.out.println(dept.toString());

    }

    @Test
    /**
     * 测试查询所有员工
     */
    public void selectAllDept(){
        List<Dept> deptList=deptMapper.selectAllDept();
        for (Dept dept : deptList) {
            System.out.println(dept.toString());
        }
    }

    @Test
    /**
     * 根据部门id查询部门信息及其下的员工信息
     */
    public void selectDeptAndEmployeeById(){
        Dept dept=deptMapper.selectDeptAndEmployeeById(2);
        System.out.println(dept.toString());
    }


}
