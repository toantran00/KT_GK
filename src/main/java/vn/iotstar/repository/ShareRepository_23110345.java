package vn.iotstar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.iotstar.entity.Share_23110345;
import java.util.List;

@Repository
public interface ShareRepository_23110345 extends JpaRepository<Share_23110345, Integer> {
    
    // Đếm số lượt share theo videoId
    long countByVideold(String videold);
    
    // Lấy danh sách share theo videoId
    List<Share_23110345> findByVideold(String videold);
}