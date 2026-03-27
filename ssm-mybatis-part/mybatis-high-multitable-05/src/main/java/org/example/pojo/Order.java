package org.example.pojo;

import lombok.Data;

@Data
public class Order {

    private Integer orderId;

    private String orderName;

    private Integer customerId;

    private Customer customer;
//    一个订单对应一个客户
//    对象装对应客户的信息

}
