package org.example.advice;


//增强累的内部要存储增强代码

import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
//    1、定义方法存储增强代码
//       具体定义几个方法由插入位置决定
//    2、使用注解配置，指定插入目标方法的位置
//       前置 @Before()
//       后置 @AfterReturning
//       异常 @AfterThrowing
//       最后 @After()
//       环绕 @Around()
//    3、配置切点表达式[选中插入的方法  切点 ]

//    4、补全注解
//        加入ioc容器 @Component
//        配置切面 @Aspect = 切点 + 增强方法

//    5、开启Aspect注解的支持
@Aspect
@Component
public class LogAdvance {

    @Before("execution(* org.example.service.impl.*.*(..))")
    public void before() {
        System.out.println("方法执行之前...");
    }
    @After("execution(* org.example.service.impl.*.*(..))")
    public void after() {
        System.out.println("方法执行之后...");
    }
    @AfterThrowing("execution(* org.example.service.impl.*.*(..))")
    public void error() {
        System.out.println("出现异常...");
    }
}
