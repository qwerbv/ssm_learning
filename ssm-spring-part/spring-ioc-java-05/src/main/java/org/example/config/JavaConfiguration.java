package org.example.config;
import com.alibaba.druid.pool.DruidDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
//java配置类 替代xml文件
//        1、包扫描注解配置
//        2、引用外部配置文件声明
//        3、声明第三方依赖的bean组件

//          步骤1、添加@Configuration注解 代表该类是一个配置类
//          步骤2、添加包扫描注解@ComponentScan
//          步骤3、添加引用外部配置文件注解@PropertySource
@ComponentScan(value = "org.example.ioc_01")
@PropertySource(value = "classpath:jdbc.properties")
@Configuration
public class JavaConfiguration {
    @Value("${jdbc.url}")
    private String url ;
    @Value("${jdbc.driver}")
    private String driver  ;
    @Value("${jdbc.password}")
    private String username ;
    @Value("${jdbc.password}")
    private String password ;

//    问题一：注解方式创建bean并注入依赖
//    将第三方组件加入到ioc容器中（非xml：注解方法）
//    方法的返回值为bean组件类型或者其他的接口和父类
//    方法的名字为bean组件的id
//    方法体可以自定义实现的过程
//    添加@Bean注解使配置类的方法存储到ioc容器中

//    问题二：周期方法
//    可以在@@Bean中指定周期方法
//    @Bean(initMethod = "init",destroyMethod = "destroy")

//    问题三：作用域
//    作用域的指定方式和原先一致：
//    @Bean(scope = ConfigrableBean.SCOPE_SINGLETON)

//    问题四：如何引用其他ioc组件
//        直接调用创建的bean组件
//        直接进行形参引入


    @Bean(name = "ergouzi")
    public DruidDataSource dataSource(){
        DruidDataSource dataSource = new DruidDataSource();
        dataSource.setUrl(url);
        dataSource.setDriverClassName(driver);
        dataSource.setUsername(username);
        dataSource.setPassword(password);
        return dataSource;
    }
    @Bean(name = "lvdandan")
    public DruidDataSource dataSource1(){
        DruidDataSource dataSource = new DruidDataSource();
        dataSource.setUrl(url);
        dataSource.setDriverClassName(driver);
        dataSource.setUsername(username);
        dataSource.setPassword(password);
        return dataSource;
    }
    public JdbcTemplate jdbcTemplate(DataSource ergouzi, DataSource lvdandan){
        JdbcTemplate jdbcTemplate = new JdbcTemplate();
        //方案1：如果其他组件也是@Bean注解创建的bean组件，那么可以直接引用
        jdbcTemplate.setDataSource(dataSource());

        //方案2：可以在形参列表声明引用其他bean组件，可以是一个也可以是多个 ioc也会注入
        //形参变量注入 要求必须有对应类型的组件 如果没有抛异常
        //如果有多个:可以使用形参名称等同于对应的beanid标识即可
        return jdbcTemplate;
    }
}
