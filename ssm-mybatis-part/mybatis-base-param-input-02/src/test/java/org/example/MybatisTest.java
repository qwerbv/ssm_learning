package org.example;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.example.mapper.EmployeeMapper;
import org.example.pojo.Employee;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;


public class MybatisTest {

    //打印日志输出文件可得id被？占位符取代，后续会赋值
    @Test
    public void test01 () throws IOException {
//        1、读取外部配置文件
        InputStream resourceAsStream = Resources.getResourceAsStream("mybatis-config.xml");

//        2、创建SqlSessionFactory对象
        SqlSessionFactory sessionFactory = new SqlSessionFactoryBuilder().build(resourceAsStream);

        //3、获取SqlSession对象(自动开启JDBC)
        SqlSession sqlSession = sessionFactory.openSession();

        //4、获取mapper代理对象
        EmployeeMapper employeeMapper = sqlSession.getMapper(EmployeeMapper.class);
        Employee employee = employeeMapper.queryById(1);
        Map<String, Object> empMap = new HashMap<>();
        empMap.put("name", "张三");    // key对应XML中的#{name}
        empMap.put("salary", 8000.0); // key对应XML中的#{salary}
        employeeMapper.insertEmployeeByMap(empMap);

        System.out.println("employee = " + employee);
//        5、管理资源或提交事务

        sqlSession.commit();


    }

}
