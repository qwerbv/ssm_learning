package org.example.ioc_03;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;

import javax.annotation.Resource;

@Controller
public class UserController {
//    <property name="userService" ref="userService"></property> 对应类型的bean装配
    //自动装配注解DI：通常加在成员变量上，也可以加载构造函数和set方法上
    @Autowired(required = false)
//    boolean required() default true;默认为必须有组件，required=false
    @Qualifier(value = "newUserServiceImpl")
    private UserService userService;

    @Resource(name = "newUserServiceImpl")
    private UserService userService1;

    public void setUserService(UserService userService) {
        this.userService = userService;
    }
    public void show(){
        String show = userService.show();
        System.out.println("show = " + show);
    }
}
