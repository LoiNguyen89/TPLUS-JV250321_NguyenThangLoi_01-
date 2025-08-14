package service.impl;

import entity.Category;
import repo.CategoryRepo;
import service.CategoryService;

import java.util.List;

public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepo categoryRepo;

    public CategoryServiceImpl(CategoryRepo categoryRepo) {
        this.categoryRepo = categoryRepo;
    }

    @Override
    public List<Category> getAll() {
        return categoryRepo.getAll();
    }

    @Override
    public boolean add(Category category) {
        return categoryRepo.add(category);
    }

    @Override
    public Category getById(int id) {
        return categoryRepo.getById(id);
    }

    @Override
    public void update(Category category) {
        categoryRepo.update(category);
    }

    @Override
    public List<Category> search(String keyword) {
        return categoryRepo.search(keyword);
    }

    @Override
    public void delete(int id) {
        categoryRepo.delete(id);
    }
}
