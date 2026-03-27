package org.example.test;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.example.mapper.UserMapper;
import org.example.pojo.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

public class MyBatisTest {

    private SqlSession sqlSession;
    @BeforeEach// Junit5的新功能，可以再每个测试方法之前指定此段
    public void init() throws IOException {
        sqlSession = new SqlSessionFactoryBuilder()
                .build(
                        Resources.getResourceAsStream("mybatis-config.xml"))
                .openSession(true);
    }

    @Test//测试插入方法
    public void testInsert(){
        User user = new User();
        user.setUsername("张三");
        user.setPassword("123456");
        UserMapper mapper = sqlSession.getMapper(UserMapper.class);
        int rows = mapper.insert(user);
        System.out.println("rows = " + rows);
        System.out.println("user = " + user);

    }

    @Test//测试更新方法
    public void testUpdate(){
        UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
        User user = userMapper.selectById(3);
//        User user = new User();
        user.setUsername("root");
        user.setPassword("111111");
        userMapper.update(user);
        user = userMapper.selectById(3);
        System.out.println(user);

    }

    @Test//测试更新方法
    public void testDelete(){
        UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
        int rows = userMapper.delete(3);
        System.out.println("rows = " + rows);
    }

    @Test//测试更新方法
    public void testSelectAll(){
        UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
        List<User> users = userMapper.selectAll();
        for (User user : users) {
            System.out.println(user);
        }
    }
    @AfterEach
    public void clear() {
        sqlSession.close();
    }

}
