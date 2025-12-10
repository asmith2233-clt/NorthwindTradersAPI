package com.pluralsight.NorthwindTraderAPI.controllers;

import com.pluralsight.NorthwindTraderAPI.model.Product;

import java.util.List;

public interface ProductDao {
    List<Product> getAll();

    Product getById(int id);

    Product insert(Product product);

    void update(int id, Product product);

    void delete(int id);
}
