package org.example.mapper;

import org.apache.ibatis.annotations.Param;
import org.example.pojo.Employee;

import java.util.List;
import java.util.Map;

public interface EmployeeMapper {
    Employee queryById(Integer id);

    int deleteById(Integer id);

    //根据工资查员工信息
    List<Employee> queryBySalary(Double salary);

//    插入员工数据
    int insertEmployee(Employee employee);

//    根据员工姓名和工资查询员工信息
    List<Employee> queryByNameAndSalary(@Param("name")String name, @Param("salary")Double salary);

//    插入员工数据，传入的是一个map(name=员工的名字，salary=员工工资)
//    Mapper中不允许方法重载，因此需要重新制定一个方法名

    int insertEmployeeByMap(Map<String,Object> data);



}

