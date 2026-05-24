package com.re.session8.repository;


import com.re.session8.model.entity.StockOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockOrderRepository
        extends JpaRepository<StockOrder, Long> {
}
