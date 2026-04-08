package com.example.stockportfoliotracker.repository;

import com.example.stockportfoliotracker.model.entity.StockHolding;
import org.springframework.data.jpa.repository.JpaRepository;

interface StockHoldingRepository extends JpaRepository<StockHolding, String> {
}
