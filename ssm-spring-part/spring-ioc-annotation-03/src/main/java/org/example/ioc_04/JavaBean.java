package org.example.ioc_04;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JavaBean {
    //基础属性注解:1、直接复制 2、注解赋值
    //注解赋值的真正作用是读取外部配置文件来给属性赋值
//        引入外部配置的默认语法 @Value(${key:value默认值})
    private String name = "zhangsan";

    @Value("18")
    private int age;

    @Value("${jdbc.username:admin}")
    private String userName;
    @Value("${jdbc.password}")
    private String password;

    @Override
    public String toString() {

        return "JavaBean{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", userName='" + userName + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
