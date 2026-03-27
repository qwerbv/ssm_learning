package org.example.ioc_02;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;


//@Scope(scopeName = ConfigurableBeanFactory.SCOPE_SINGLETON)//单例 默认值
@Scope(scopeName = ConfigurableBeanFactory.SCOPE_PROTOTYPE) //多例
@Component
public class JavaBean {

    //周期方法名随意 没有形参
    @PostConstruct
    public void init(){
        System.out.println("init");
    }

    //单例模式下会自动调用destroy方法，多例情况下不会自动调用
    @PreDestroy
        public void destroy(){
        System.out.println("destroy");
    }
}
