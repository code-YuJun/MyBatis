package com.study.java.mapper;

import com.study.java.pojo.Employee;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public interface EmployeeMapper {
    // 根据员工id查询员工数据方法
    Employee selectEmployee(Integer empId);
    // 员工姓名和工资查询员工信息
    List<Employee> queryByNameAndSalary(@Param("a") String name, @Param("b") Double salary);
    // 插入员工数据，传入的是一个 map，(name=员工的名字,salary=员工的薪水)
    int insertEmpMap(Map data);

    // 如果是 dml 语句（插入、修改、删除）返回值都是 int
    // 根据 id 查询员工姓名
    String queryNameById(Integer id);
    // 用 id 查询用户
    Employee queryById(Integer empId);
    // 返回值是 Map
    // 查询部门的最高工资和平均工资
    Map<String, Object> selectEmpNameAndMaxSalary();
    // 返回值是 List
    List<Employee> selectAll();

    // 主键回显
    // 自增长
    // 插入一个员工对象，获取插入数据的主键
    int insertEmployee(Employee employee);

}
