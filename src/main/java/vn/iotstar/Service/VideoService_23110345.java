package vn.iotstar.Service;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import vn.iotstar.entity.Video_23110345;

public interface VideoService_23110345 {
    
    // CRUD operations
    Video_23110345 save(Video_23110345 video);
    Optional<Video_23110345> findById(String videold);
    void deleteById(String videold);
    boolean existsById(String videold);
    
    // Pagination and searching
    Page<Video_23110345> findAll(Pageable pageable);
    Page<Video_23110345> findByActive(Boolean active, Pageable pageable);
    Page<Video_23110345> findByCategoryId(int categoryId, Pageable pageable);
    Page<Video_23110345> findByTitleContaining(String title, Pageable pageable);
    Page<Video_23110345> findByTitleContainingAndActive(String title, Boolean active, Pageable pageable);
    
    // Statistics
    long count();
    long countByActive(Boolean active);
    
    // Business logic
    void incrementViews(String videold);
    Video_23110345 toggleActive(String videold);
}