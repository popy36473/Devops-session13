package ra.demo.service;

import ra.demo.model.entity.Category;

import java.util.List;

public interface CategoryService {
    public List<Category> getCategories();
    public Category getCategoriesById(String cateId);
    public Category insertCategory(Category category);
    public  Category updateCategory(String id,Category category);
    void deleteCategory(String cateId);
    public List<Category> findCategoriesByName(String cateName);
}
