package org.example.advice;

//定义四个增强方法，获取目标方法信息 返回值 异常对象

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;

import java.lang.reflect.Modifier;
//1、定义方法 - 增强代码
//2、使用注解指定对应的位置
//3、配置切点表达式选中方法
//4、切面和ioc配置
//5、开启AspectJ注解支持


//    在增强方法中获取目标方法信息：
//        1、全部增强方法中，获取目标方法的信息（JoinPoint joinPoint）包含目标方法信息
//        2、返回的结果 @AfterReturning
//            (Object result) result接收返回结果
//            @AfterReturning(value = "execution(* org..impl.*.*(..))", returning = "指定形参名")
//        3、异常的信息 @AfterThrowing
//            (Throwable e) e接收异常对象
//            @AfterThrowing(value = "execution(* org..impl.*.*(..))", throwing = "e")





@Aspect
public class MyAdvance {
    //    切点表达式的提取和复用：
//        1、当前类中提取
//           定义一个空方法
//           注解@Pointcut
//           在增强注解中引用切点表达式
//          2、创建一个存储切点的类
//             单独维护切点表达式
//    @Pointcut("execution(* org..impl.*.*(..))")
//    public void pointCut() {}
    @Before("org.example.pointcut.MyPointCut.pointCut()")
    public void before(JoinPoint joinPoint) {
        //1、获取方法所属的类的信息
        String simpleName = joinPoint.getTarget().getClass().getSimpleName();
        //2、获取方法名
        int motifiers = joinPoint.getSignature().getModifiers();
        String modifiers = Modifier.toString(motifiers);
        String methodName = joinPoint.getSignature().getName();
        //3、获取方法参数
        Object[] args = joinPoint.getArgs();

    }

    @AfterReturning(value = "execution(* org..impl.*.*(..))",returning = "result")
    public void afterReturning(JoinPoint joinPoint ,Object result) {

    }

    @After("execution(* org..impl.*.*(..))")
    public void after(JoinPoint joinPoint) {

    }

    @AfterThrowing(value = "execution(* org..impl.*.*(..))",throwing = "throwable")
    public void afterThrowing(JoinPoint joinPoint,Throwable throwable) {

    }



}
