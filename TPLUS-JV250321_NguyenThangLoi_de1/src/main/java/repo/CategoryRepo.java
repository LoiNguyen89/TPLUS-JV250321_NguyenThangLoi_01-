package repo;

import entity.Category;

import java.util.List;

public interface CategoryRepo {

    List<Category> getAll();

    boolean add(Category category);

    Category getById(int id);

    void update(Category category);

    List<Category> search(String keyword);

    void delete(int id);
}
