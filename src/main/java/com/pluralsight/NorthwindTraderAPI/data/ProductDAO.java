package com.pluralsight.NorthwindTraderAPI.data;

import com.pluralsight.NorthwindTraderAPI.model.Product;

import java.sql.SQLException;
import java.util.List;

public interface ProductDAO {
    List<Product> getAll() ;
    Product getById(int id) ;
    Product insert(Product product) ;
    void update(int id, Product product) ;
    void delete(int id) ;
}
