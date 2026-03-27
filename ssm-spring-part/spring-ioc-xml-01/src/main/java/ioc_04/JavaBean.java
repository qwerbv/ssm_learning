package ioc_04;

public class JavaBean {

//    必须是public 必须是void返回值 必须是无参的 命名不做要求
    public void init(){
        System.out.println("初始化方法");
    }

    public void destroy(){
        System.out.println("销毁方法");
    }


}
