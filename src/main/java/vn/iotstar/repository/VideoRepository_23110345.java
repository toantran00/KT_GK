package vn.iotstar.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import vn.iotstar.entity.Video_23110345;

@Repository
public interface VideoRepository_23110345 extends JpaRepository<Video_23110345, String> {
    
    // Tìm tất cả video có phân trang
    Page<Video_23110345> findAll(Pageable pageable);
    
    // Tìm video theo trạng thái active
    Page<Video_23110345> findByActive(Boolean active, Pageable pageable);
    
    // Tìm video theo category
    Page<Video_23110345> findByCategoryId(int categoryId, Pageable pageable);
    
    // Tìm video theo title (tìm kiếm)
    Page<Video_23110345> findByTitleContainingIgnoreCase(String title, Pageable pageable);
    
    // Tìm video theo title và active
    Page<Video_23110345> findByTitleContainingIgnoreCaseAndActive(String title, Boolean active, Pageable pageable);
    
    // Lấy video theo lượt xem cao nhất
    @Query("SELECT v FROM Video_23110345 v ORDER BY v.views DESC")
    List<Video_23110345> findTopByViews(Pageable pageable);
    
    // Đếm tổng số video
    long count();
    
    // Đếm video theo trạng thái
    long countByActive(Boolean active);
    
    // Kiểm tra videold có tồn tại không
    boolean existsByVideold(String videold);
}