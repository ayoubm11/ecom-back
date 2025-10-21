package com.ecom.ecom.services;

import com.ecom.ecom.entities.OrderItem;

import java.util.List;

public interface OrderItemService {
    void createOrderItem(OrderItem orderItem);
    List<OrderItem> findAll();
    void editOrderItem(OrderItem orderItem, long id);
    void delete(long id);
    void deleteAll();
}
