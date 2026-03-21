package com.study.java.mapper;

import com.study.java.pojo.Order;

public interface OrderMapper {
    // 对一映射（查询订单相关的信息） 订单 ： 客户 1 对 1
    Order queryOrderById(Integer orderId);
}
