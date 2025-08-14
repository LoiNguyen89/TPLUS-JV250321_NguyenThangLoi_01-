package repo;

import entity.Product;

import java.util.List;

public interface ProductRepo {

    void add(Product product);

    Product getById(int id);

    void update(Product product);

    List<Product> search(String keyword);

    void delete(int id);
}
