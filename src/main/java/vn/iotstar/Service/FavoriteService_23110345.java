package vn.iotstar.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import vn.iotstar.entity.Favorite_23110345;
import java.util.Optional;

public interface FavoriteService_23110345 {
    long countByVideoId(String videold);
    Page<Favorite_23110345> findByVideoId(String videold, Pageable pageable);
    Favorite_23110345 save(Favorite_23110345 favorite);
    void deleteById(int favoriteld);
    Optional<Favorite_23110345> findByUsernameAndVideoId(String username, String videold);
}