package org.example.mapper;

import org.apache.ibatis.annotations.Param;
import org.example.pojo.Employee;


import java.util.List;

public interface EmployeeMapper {

//    根据员工姓名和工资查询员工信息
    List<Employee> query(@Param("name")String name, @Param("salary")Double salary);

    List<Employee> queryTrim(@Param("name")String name, @Param("salary")Double salary);
//根据员工id更新员工的数据 要求传入的name和salary部位null才更新
    int update(Employee  employee);

    List<Employee> queryBatch( @Param("ids") List< Integer> ids);
}


