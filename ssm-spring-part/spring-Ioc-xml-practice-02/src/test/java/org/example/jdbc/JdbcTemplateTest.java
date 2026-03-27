package org.example.jdbc;

import com.alibaba.druid.pool.DruidDataSource;
import org.example.controller.StudentController;
import org.example.pojo.Student;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.lang.Nullable;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class JdbcTemplateTest {
    public void testForJava(){

//        JdbcTemplate简化数据库的crud 不提供连接数据池
//        DruidDataSource负责连接和创建数据库驱动的注册等等


        //0、创建一个连接池对象
        DruidDataSource dataSource = new DruidDataSource();
        dataSource.setUrl("jdbc:mysql:///stydb");   //url地址
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");  //jdbc驱动
        dataSource.setUsername("root");
        dataSource.setPassword("123456");

        //1、创建JdbcTemplate对象
        JdbcTemplate jdbcTemplate = new JdbcTemplate();
        jdbcTemplate.setDataSource(dataSource);     //连接池对象
        //2、调用方法
//        jdbcTemplate.update();
//        jdbcTemplate.queryForObject();查询对象
//        jdbcTemplate.query();查询集合

    }

    //通过Ioc容器读取配置的JdbcTemplate组件
    @Test
    public void testForIoc(){
//        1、创建Ioc容器
        ApplicationContext applicationContext =
                new ClassPathXmlApplicationContext("spring-01.xml");

//        2、获取JdbcTemplate组件
        JdbcTemplate jdbcTemplate = applicationContext.getBean("jdbcTemplate", JdbcTemplate.class);

//        3、进行数据库crud动作
//        3.1 插入 修改和删除都是DML，使用update
        String sql = "insert into students(id,name,gender,age,class)values(?,?,?,?,?)";
//        参数一：String sql 可以带占位符？  ？只能代替值 不能代关键字和容器名
//        参数二：Object... args 占位符对应的参数值
//        返回值：int  影响函数的行数
        int rows = jdbcTemplate.update(sql,9,"小王","男",18,"三年二班");

//        3.2 查询单条数据
//        根据id查询学生数据 返回一个对应的实体对象
        sql = "select * from students where id = ?";
//        参数1：String sql 可以使用占位符？
//        参数2：RowMapper 列名和属性名的映射器接口
//        参数3：Object... args 占位符对应的参数值
//        返回值：rowMapper的指定对象

        Student student1 = jdbcTemplate.queryForObject(sql, new RowMapper<Student>() {
            @Nullable
            @Override
            public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
                //rs 结果集
                //rowNum 行数
                //rs结果集中获取列的值 复制给实体类对象即可
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setGender(rs.getString("gender"));
                student.setAge(rs.getInt("age"));
                student.setClasses(rs.getString("class"));
                return student;
            }
        }, 1);
        System.out.println("student1 = " + student1);

        //3.3 查询所有学生数据数据
        sql = "select * from students";

        //BeanPropertyRowMapper 帮助我们自动映射列和属性值，要求列名和属性名一致
        List<Student> students = jdbcTemplate.query(sql, new BeanPropertyRowMapper<Student>(Student.class));
        System.out.println("studentList = " + students);


    }
    //从ioc容器中获取controller并调用业务 内部是Ioc同期进行组装
    @Test
    public void testQueryAll(){
        //1、创建ioc容器
        ClassPathXmlApplicationContext applicationContext =
                new ClassPathXmlApplicationContext("spring-02.xml");
        //2、获取controller对象
        StudentController studentController = applicationContext.getBean("studentController", StudentController.class);
        //3、调用业务
        studentController.findAll();
        //4、关闭ioc容器
        applicationContext.close();

    }

}
