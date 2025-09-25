package vn.iotstar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.iotstar.entity.Favorite_23110345;
import java.util.List;
import java.util.Optional;

@Repository
public interface FavoriteRepository_23110345 extends JpaRepository<Favorite_23110345, Integer> {
    
    // Đếm số lượt thích theo videoId
    long countByVideold(String videold);
    
    // Tìm favorite theo username và videold
    Optional<Favorite_23110345> findByUsernameAndVideold(String username, String videold);
    
    // Lấy danh sách favorite theo videoId
    List<Favorite_23110345> findByVideold(String videold);
}