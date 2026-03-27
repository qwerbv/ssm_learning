package org.example.test;

import org.example.config.JavaConfiguration;
import org.example.config.JavaConfigurationA;
import org.example.config.JavaConfigurationB;
import org.example.ioc_01.StudentController;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class SpringIocTest {
    @Test
    public void test(){
        //创建ioc容器 通过读取配置类方法创建
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(JavaConfiguration.class);

        // 修正类型错误：将 ApplicationConfigApplicationContext 改为 ApplicationContext
        // 或者直接使用 var (Java 10+) 或 AnnotationConfigApplicationContext 类型
        ApplicationContext applicationContext1 =
                new AnnotationConfigApplicationContext();
        ((AnnotationConfigApplicationContext) applicationContext1).register(JavaConfiguration.class);
        ((AnnotationConfigApplicationContext)applicationContext1).refresh();


        StudentController bean = applicationContext.getBean(StudentController.class);
        System.out.println("bean = " + bean);

    }

    @Test
    public void test01(){
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(JavaConfigurationA.class);
    }
}
