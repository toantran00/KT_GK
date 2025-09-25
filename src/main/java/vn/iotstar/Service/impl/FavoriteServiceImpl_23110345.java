package vn.iotstar.Service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.iotstar.Service.FavoriteService_23110345;
import vn.iotstar.entity.Favorite_23110345;
import vn.iotstar.repository.FavoriteRepository_23110345;
import java.util.Optional;

@Service
public class FavoriteServiceImpl_23110345 implements FavoriteService_23110345 {
    
    @Autowired
    private FavoriteRepository_23110345 favoriteRepository;
    
    @Override
    public long countByVideoId(String videold) {
        return favoriteRepository.countByVideold(videold);
    }
    
    @Override
    public Page<Favorite_23110345> findByVideoId(String videold, Pageable pageable) {
        return null;
    }
    
    @Override
    public Favorite_23110345 save(Favorite_23110345 favorite) {
        return favoriteRepository.save(favorite);
    }
    
    @Override
    public void deleteById(int favoriteld) {
        favoriteRepository.deleteById(favoriteld);
    }
    
    @Override
    public Optional<Favorite_23110345> findByUsernameAndVideoId(String username, String videold) {
        return favoriteRepository.findByUsernameAndVideold(username, videold);
    }
}