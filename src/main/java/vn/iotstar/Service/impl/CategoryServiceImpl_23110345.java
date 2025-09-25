package vn.iotstar.Service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.iotstar.Service.CategoryService_23110345;
import vn.iotstar.entity.Category_23110345;
import vn.iotstar.repository.CategoryRepository_23110345;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl_23110345 implements CategoryService_23110345 {
    
    @Autowired
    private CategoryRepository_23110345 categoryRepository;
    
    @Override
    public List<Category_23110345> findAll() {
        return categoryRepository.findAll();
    }
    
    @Override
    public Optional<Category_23110345> findById(Integer categoryId) {
        return categoryRepository.findById(categoryId);
    }
    
    @Override
    public Category_23110345 save(Category_23110345 category) {
        return categoryRepository.save(category);
    }
    
    @Override
    public void deleteById(Integer categoryId) {
        categoryRepository.deleteById(categoryId);
    }
    
    @Override
    public boolean existsById(Integer categoryId) {
        return categoryRepository.existsById(categoryId);
    }
}