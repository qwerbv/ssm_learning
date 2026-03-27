package org.example.test;

import org.example.ioc_01.XxxDao;
import org.example.ioc_02.JavaBean;
import org.example.ioc_03.UserController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class SpringIocTest {

    @Test
    public void testIoc_01(){

        ClassPathXmlApplicationContext applicationContext =
                new ClassPathXmlApplicationContext("spring-01.xml");

        XxxDao xxxDao = applicationContext.getBean(XxxDao.class);
        System.out.println("xxxDao = " + xxxDao);

        Object xxxService = applicationContext.getBean("xxxService");
        System.out.println("xxxService = " + xxxService);

        applicationContext.close();


    }

    @Test
    public void testIoc_02(){
        ClassPathXmlApplicationContext applicationContext =
                new ClassPathXmlApplicationContext("spring-02.xml");

        JavaBean bean1 = applicationContext.getBean(JavaBean.class);
        JavaBean bean2 = applicationContext.getBean(JavaBean.class);
        System.out.println(bean1 == bean2);

        applicationContext.close();
        //测试单例和多例不同作用域注解模式下的声明周期方法调用情况
    }



    @Test
    public void testIoc_03(){
        ClassPathXmlApplicationContext applicationContext =
                new ClassPathXmlApplicationContext("spring-03.xml");

        UserController userController = applicationContext.getBean(UserController.class);
//        场景1：ioc容器中有一个UserService接口对应的实现类对象
        userController.show();
//        场景2：ioc容器没有默认的类型：
//        @Autowired 使用对应组件进行装配，默认情况下至少有一个bean 否则报错

//        场景3：ioc容器中有多个类型对应的实现类对象 @Autowired无法选择
//        解决1：成员属性名指定@Autowired 多个组件的时候，默认会根据成员属性名进行查找
//        解决2：@Qualifier 指定bean的id 进行装配 必须配合@Autowired使用

//        优化 可以指定name名称查找!  @Resource(name='test') == @Autowired + @Qualifier(value='test')

        applicationContext.close();

    }

    @Test
    public void testIoc_04(){
        ClassPathXmlApplicationContext applicationContext =
                new ClassPathXmlApplicationContext("spring-04.xml");
        //有配置值就读配置值，无配置值读默认值
        org.example.ioc_04.JavaBean bean = applicationContext.getBean(org.example.ioc_04.JavaBean.class);
        System.out.println("bean = " + bean);
    }

}
