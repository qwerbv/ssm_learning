package org.example.pojo;

import lombok.Data;

@Data   //使用插件，注解相当于添加getter和setter方法和toString方法
public class User {
    private Integer id;

    private String username;

    private String password;
}
