package org.example;


import org.example.config.JavaConfig;
import org.example.service.Calculator;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@SpringJUnitConfig(value = JavaConfig.class)
public class SpringAopTest {

    //这里无法使用实现类对象进行代理，因为采用的是jdk实现方式：需要代理去继承接口
    //实际调用的对象也是代理对象
    @Autowired
    private Calculator calculator;


    @Test
    public void test() {
        int add = calculator.add(1, 2);
        System.out.println("add = " + add);
    }



}
