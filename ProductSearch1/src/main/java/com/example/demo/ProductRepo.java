package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {

    // ---------------- BASIC ----------------
    List<Product> findByCategory(String category);

    Optional<Product> findByName(String name);   // ✅ Only this version

    // ---------------- AND ----------------
    List<Product> findByCategoryAndPriceGreaterThan(String category, double price);

    // ---------------- OR ----------------
    List<Product> findByCategoryOrName(String category, String name);

    // ---------------- BETWEEN ----------------
    List<Product> findByPriceBetween(double min, double max);

    // ---------------- LIKE ----------------
    List<Product> findByNameLike(String pattern);

    // ---------------- GREATER THAN ----------------
    List<Product> findByPriceGreaterThan(double price);

    // ---------------- COUNT ----------------
    long countByCategory(String category);

    // ---------------- EXISTS ----------------
    boolean existsByName(String name);

    // ---------------- DELETE ----------------
    @Transactional
    void deleteByName(String name);

    // ---------------- JPQL SORT ----------------
    @Query("SELECT p FROM Product p ORDER BY p.price ASC")
    List<Product> sortByPrice();
}