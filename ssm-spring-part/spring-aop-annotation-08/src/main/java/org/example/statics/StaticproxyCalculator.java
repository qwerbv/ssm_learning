package org.example.statics;


import org.example.Calculator;

//代理类
public class StaticproxyCalculator implements Calculator {

    private Calculator target;

    public StaticproxyCalculator(Calculator target) {
        this.target= target;
    }
    @Override
    public int add(int i, int j) {
        System.out.println(" i = " + i + " j = " + j);
        int result = target.add(i, j);
        System.out.println(" result = " + result);

        return result;
    }

    @Override
    public int sub(int i, int j) {

        int result = i - j;

        return result;
    }

    @Override
    public int mul(int i, int j) {

        int result = i * j;

        return result;
    }

    @Override
    public int div(int i, int j) {

        int result = i / j;

        return result;
    }
}
