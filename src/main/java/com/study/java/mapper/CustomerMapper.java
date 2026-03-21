package com.study.java.mapper;

import com.study.java.pojo.Customer;

import java.util.List;

public interface CustomerMapper {
    // 对多映射（查询客户关联的订单信息）
    // 查询所有客户信息以及客户对应的订单信息
    List<Customer> queryList();
}
