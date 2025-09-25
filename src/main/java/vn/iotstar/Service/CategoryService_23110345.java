package vn.iotstar.Service;

import java.util.List;
import java.util.Optional;
import vn.iotstar.entity.Category_23110345;

public interface CategoryService_23110345 {
    List<Category_23110345> findAll();
    Optional<Category_23110345> findById(Integer categoryId);
    Category_23110345 save(Category_23110345 category);
    void deleteById(Integer categoryId);
    boolean existsById(Integer categoryId);
}