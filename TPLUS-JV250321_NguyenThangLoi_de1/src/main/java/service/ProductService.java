package service;

import entity.Category;
import entity.Product;

import java.sql.SQLException;
import java.util.List;

public interface ProductService {
    List<Product> getAll();

    void add(Product product);

    Product getById(int id);

    void update(Product product);

    List<Product> search(String keyword);

    void delete(int id);
}
