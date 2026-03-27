package org.example.pointcut;

import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;


//创建一个切点表达式专用类
@Component
public class MyPointCut {
    @Pointcut("execution(* org..impl.*.*(..))")
    public void pointCut() {}
}
