package ioc_05;

import org.springframework.beans.factory.FactoryBean;
import org.springframework.lang.Nullable;

public class JavaBeanFactoryBean implements FactoryBean<JavaBean> {

    private String value;

    public void setValue(String value) {
        this.value = value;
    }
    @Nullable
    @Override
    public JavaBean getObject() throws Exception {
        //重写工厂方法，使用自己的方式实例化对象
//        return null;
        JavaBean javaBean = new JavaBean();
        javaBean.setName(value);
        return javaBean;
    }

    @Nullable
    @Override
    public Class<?> getObjectType() {
        return null;
    }

    @Override
    public boolean isSingleton() {
        return FactoryBean.super.isSingleton();
    }
}
