package org.example;

import org.example.statics.StaticproxyCalculator;

public class UseStaticAop {
    public static void main(String[] args) {

        //一个接口实现两种类，主功能类和代理类，代理类中创建主类的实例调用核心方法
        Calculator target = new CalculatorImpl();
        StaticproxyCalculator proxyCalculator = new StaticproxyCalculator(target);
        proxyCalculator.add(1,2);
        System.out.println("proxyCalculator = " + proxyCalculator);
    }
}
