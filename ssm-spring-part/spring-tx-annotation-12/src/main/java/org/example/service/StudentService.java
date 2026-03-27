package org.example.service;

import org.example.dao.StudentDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class StudentService {

    @Autowired
    private StudentDao studentDao;

    //@Transactional:加到方法上说明当前方法由事务。加到类上说明类下的所有方法都有事务
    //事务属性在方法和类上都可以设置，但方法上的属性会默认覆盖掉类上的属性，如果在类上设置超时时间而方法上不设置的话，默认为方法上超时-1覆盖类上的超时时间


    //指定异常回滚和指定异常不回滚
//        默认情况下，指定运行时异常事务才会发生回滚，其他异常不回滚
//        我们可以指定Exception异常来控制所有异常都回滚rollbackFor = Exception.class
//        noRollbackFor = 回滚异常范围内，控制某个异常不回滚
    @Transactional(readOnly = false,timeout = 3,rollbackFor = Exception.class,isolation = Isolation.READ_COMMITTED)
    public void changeInfo(){
        studentDao.updateAgeById(100,1);
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
//        int i = 10/0;
        System.out.println("-----------");
        studentDao.updateNameById("test1",1);
    }
}
