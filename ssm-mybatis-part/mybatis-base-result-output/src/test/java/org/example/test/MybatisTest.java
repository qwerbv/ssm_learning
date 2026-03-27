package org.example.test;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.example.mapper.EmployeeMapper;
import org.example.mapper.TeacherMapper;
import org.example.pojo.Employee;
import org.example.pojo.Teacher;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

public class MybatisTest {

    @Test
    public void test01() throws IOException {

        // ②以输入流的形式加载Mybatis配置文件
        InputStream inputStream = Resources.getResourceAsStream("mybatis-config.xml");

        // ③基于读取Mybatis配置文件的输入流创建SqlSessionFactory对象
        SqlSessionFactory sessionFactory = new SqlSessionFactoryBuilder().build(inputStream);

        // 2.使用SqlSessionFactory对象开启一个会话
        // true:自动提交事务 设置自动提交事务 不需要commit
        SqlSession session = sessionFactory.openSession(true);

        // 3.根据EmployeeMapper接口的Class对象获取Mapper接口类型的对象(动态代理技术)
        EmployeeMapper employeeMapper = session.getMapper(EmployeeMapper.class);

        // 4. 调用代理类方法既可以触发对应的SQL语句
        Employee employee = new Employee();
        employee.setEmpSalary(888.0);
        employee.setEmpName("二狗子");
        int rows = employeeMapper.insert(employee);
        System.out.println(employee.getEmpId());
        System.out.println("rows = " + rows);

        // 执行非查询语句 默认开启事务，如果不提交不会更新数据库
        session.commit(); //提交事务 [DQL不需要,其他需要]
        session.close(); //关闭会话
    }

    @Test
    public void test02() throws IOException {

        // ②以输入流的形式加载Mybatis配置文件
        InputStream inputStream = Resources.getResourceAsStream("mybatis-config.xml");

        // ③基于读取Mybatis配置文件的输入流创建SqlSessionFactory对象
        SqlSessionFactory sessionFactory = new SqlSessionFactoryBuilder().build(inputStream);

        // 2.使用SqlSessionFactory对象开启一个会话
        // true:自动提交事务 设置自动提交事务 不需要commit
        SqlSession session = sessionFactory.openSession(true);

        // 3.根据EmployeeMapper接口的Class对象获取Mapper接口类型的对象(动态代理技术)
        TeacherMapper teacherMapper = session.getMapper(TeacherMapper.class);
        Teacher teacher = new Teacher();
        teacher.settName("张三");

        //手动维护非自增的主键
        String id = UUID.randomUUID().toString().replaceAll("-", "");
        teacher.settId(id);
        int rows = teacherMapper.insertTeacher(teacher);
        System.out.println("rows = " + rows);

        session.close(); //关闭会话
    }
}
