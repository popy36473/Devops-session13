package ra.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.demo.model.entity.Category;
import ra.demo.repository.CategoryRepository;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class CategoryImpl implements CategoryService{
    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public List<Category> getCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public Category getCategoriesById(String cateId) {
        Category category = categoryRepository.findById(cateId).orElseThrow(()-> new NoSuchElementException("Không tồn tại danh mục có mã "+ cateId));
        return category;
    }

    @Override
    public Category insertCategory(Category category) {
        return categoryRepository.save(category);
    }

    @Override
    public Category updateCategory(String cateId,Category category) {
        categoryRepository.findById(cateId).orElseThrow(()-> new NoSuchElementException("Không tồn tại danh mục có mã "+ cateId));
        category.setCateId(cateId);
        return categoryRepository.save(category);
    }

    @Override
    public void deleteCategory(String cateId) {
        categoryRepository.findById(cateId).orElseThrow(()-> new NoSuchElementException("Không tồn tại danh mục có mã "+ cateId));
        categoryRepository.deleteById(cateId);
    }

    @Override
    public List<Category> findCategoriesByName(String cateName) {
        return categoryRepository.findAllByCateNameContaining(cateName);
    }
}
