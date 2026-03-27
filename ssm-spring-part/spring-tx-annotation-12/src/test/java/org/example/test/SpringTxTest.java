package org.example.test;


import org.example.config.JavaConfinguration;
import org.example.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@SpringJUnitConfig(JavaConfinguration.class)
public class SpringTxTest {

    @Autowired
    private StudentService studentService;

    @Test
    public void test() {
        studentService.changeInfo();
    }
}
