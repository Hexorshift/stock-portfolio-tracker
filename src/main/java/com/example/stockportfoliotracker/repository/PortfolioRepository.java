package com.example.stockportfoliotracker.repository;

import com.example.stockportfoliotracker.model.entity.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;

interface PortfolioRepository extends JpaRepository<Portfolio, String> {
}
