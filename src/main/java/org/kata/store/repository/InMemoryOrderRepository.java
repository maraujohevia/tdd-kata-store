package org.kata.store.repository;

import org.kata.store.domain.Order;

public class InMemoryOrderRepository implements OrderRepository{

    @Override
    public void save(Order order) {}
    
    @Override
    public Order findById(int id) {
       return null;
    }

   
}
