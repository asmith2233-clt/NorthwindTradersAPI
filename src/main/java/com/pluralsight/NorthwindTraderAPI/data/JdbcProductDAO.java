package com.pluralsight.NorthwindTraderAPI.data;

import com.pluralsight.NorthwindTraderAPI.controllers.ProductDao;
import com.pluralsight.NorthwindTraderAPI.model.Product;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class JdbcProductDAO implements ProductDao {


    @Override
    public List<Product> getAll() {
        return List.of();
    }

    @Override
    public Product getById(int id) {
        return null;
    }

    @Override
    public Product insert(Product product) {
        return null;
    }

    @Override
    public void update(int id, Product product){

    }

    @Override
    public void delete(int id){

    }
}
