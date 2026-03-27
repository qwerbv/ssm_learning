package test;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import org.example.mapper.EmployeeMapper;
import org.example.pojo.Employee;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

public class MybatisTest {
    private SqlSession sqlSession;
    @BeforeEach// Junit5的新功能，可以再每个测试方法之前指定此段
    public void init() throws IOException {
        sqlSession = new SqlSessionFactoryBuilder()
                .build(
                        Resources.getResourceAsStream("mybatis-config.xml"))
                .openSession(true);
    }

    @AfterEach
    public void clear() {
        sqlSession.close();
    }

    @Test
    public void testQueryList() {
        EmployeeMapper mapper = sqlSession.getMapper(EmployeeMapper.class);
//        调用之前，先设置分页数据（当前是第几页，每页显示多少条数据）
        PageHelper.startPage(1, 2);
        List<Employee> list = mapper.queryList();
//        将查询数据封装到PageInfo对象中（一共有多少页，一共有多少条等等）
        PageInfo<Employee> pageInfo = new PageInfo<>(list);

    }

}
