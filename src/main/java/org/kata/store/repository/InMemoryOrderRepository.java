package org.kata.store.repository;

import java.util.HashMap;
import java.util.Map;

import org.kata.store.domain.Order;

public class InMemoryOrderRepository implements OrderRepository{
    private Map<Integer, Order> orders = new HashMap<>();

    @Override
    public void save(Order order) {
        orders.put(order.getId(), order);
    }

    @Override
    public Order findById(int id) {
       return orders.get(id);
    }

    
   
}
