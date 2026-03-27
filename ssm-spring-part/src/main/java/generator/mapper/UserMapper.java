package generator.mapper;

import generator.org.example.pojo.User;

/**
* @author Administrator
* @description 针对表【user】的数据库操作Mapper
* @createDate 2026-03-20 09:39:22
* @Entity generator.org.example.pojo.User
*/
public interface UserMapper {

    int deleteByPrimaryKey(Long id);

    int insert(User record);

    int insertSelective(User record);

    User selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(User record);

    int updateByPrimaryKey(User record);

}
