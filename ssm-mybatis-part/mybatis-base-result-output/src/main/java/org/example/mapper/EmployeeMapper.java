package org.example.mapper;

import org.example.pojo.Employee;

import java.util.List;
import java.util.Map;

public interface EmployeeMapper {

//    如果是dml语句（插入、修改、删除），返回值都是int
    int deleteById(Integer empId);

//    指定输出类型 查询语句
    String queryNameById(Integer empId);

    Double querySalaryById(Integer empId);

    // 返回单个实体类型
    Employee queryById(Integer empId);

    // 查询部门的最高工资和平均工资
    Map<String, Object> selectEmpNameAndMaxSalary(Integer empId);

    List<String> queryNameBySalary(Double salary);

    List<Employee> queryAll();

//    员工插入
    int insert(Employee employee);







}

