package org.example.test;

import ioc_03.HappyComponent;
import ioc_05.JavaBean;
import ioc_04.JavaBean2;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringIocTest {

//    日和创建ioc容器并读取配置文件
    public void createIoc() {
//        创建容器 选择合适容器实现即可
//        实现类：
//                可以直接通过构造函数实例化
//                ClassPathXmlApplicationContext  读取类路径下的xml文件   读取字节码文件内容
//                FileSystemXmlApplicationContext  读取制定文件位置的xml配置方式
//                AnnotationConfigApplicationContext  读取配置类方式的Ioc容器
//                WebApplicationContext               web项目专属的配置Ioc容器

//        方式一：直接创建同期并制定配置文件即可，构造函数中的配置文件路径可以写一个或多个

        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("Spring-03.xml");
//        方式二：先创建Ioc容器，在指定配置文件，最后刷新（实际是方法一的底层原理）
        ClassPathXmlApplicationContext applicationContext1 = new ClassPathXmlApplicationContext();
        applicationContext1.setConfigLocation("Spring-03.xml");
        applicationContext1.refresh();
    }


//    如何在ioc容器中获取组件bean
    public void getBeanFromIoc() {
//        1.创建Ioc容器对象
        ClassPathXmlApplicationContext applicationContext1 = new ClassPathXmlApplicationContext();
        applicationContext1.setConfigLocation("Spring-03.xml");
        applicationContext1.refresh();



//        2.读取Ioc容器的组件（获取bean）
//        方案一：直接根据beanId获取，返回值类型是Object 需要强转[不推荐]
        HappyComponent happyComponent = (HappyComponent) applicationContext1.getBean("happyComponent");

//        方案二：根据beanId，同时指定类型class
        HappyComponent happyComponent1 = applicationContext1.getBean("happyComponent", HappyComponent.class);

//        方案三：直接根据类型获取
//        根据bean类型获取时，同一个类型的bean只能有一个
//        如果Ioc容器中存在多个相同类型的bean，会出现NoUniqueBeanDefinitionException
//        Ioc的配置一定是实现类，但是可以根据接口类型获取值
//        A happyComponent = applicationContext1.getBean(A.class);假设HappyConponent实现A接口
        HappyComponent happyComponent2 = applicationContext1.getBean(HappyComponent.class);
        happyComponent2.doWork();

        //bean在容器中实例化了一个对象，getbean只是取到了这个对象，但本质上都是同一个
        System.out.println(happyComponent == happyComponent2);

    }


//测试Ioc配置初始化和销毁方法的触发
    @Test
    public void test_04(){
//        创建Ioc容器就会进行组件对象的实例化 -> init()
        ClassPathXmlApplicationContext applicationContext1 =
                new ClassPathXmlApplicationContext("spring-04.xml");

//        ioc ->  容器调用destory
//        ioc容器立即释放，死了
//        2、正常结束调用desdroy
        applicationContext1.close();
    }

    @Test
    public void test_05(){
        ClassPathXmlApplicationContext applicationContext2 =
                new ClassPathXmlApplicationContext("spring-04.xml");
        JavaBean2 bean = applicationContext2.getBean(JavaBean2.class);
        JavaBean2 bean2 = applicationContext2.getBean(JavaBean2.class);

        //通过对Bean配置不同的作用域参数得到不同的结果：默认singleton（单例），prototype（多例）
        System.out.println(bean == bean2);

    }

    @Test
    public void test_06(){

        //通过标准化工厂拿到实例对象javaBean
        ClassPathXmlApplicationContext applicationContext2 =
                new ClassPathXmlApplicationContext("spring-05.xml");
        JavaBean javaBean = applicationContext2.getBean("javaBean",JavaBean.class);
        System.out.println("javaBean = " + javaBean);
        //工厂对象实际也在容器中 工厂标识：&id值
        Object factoryBean = applicationContext2.getBean("&javaBean");
        System.out.println("factoryBean = " + factoryBean);
    }

}

