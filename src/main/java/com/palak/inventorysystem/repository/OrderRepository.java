package com.palak.inventorysystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.palak.inventorysystem.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}