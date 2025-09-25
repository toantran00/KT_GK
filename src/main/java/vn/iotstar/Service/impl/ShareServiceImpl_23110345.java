package vn.iotstar.Service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.iotstar.Service.ShareService_23110345;
import vn.iotstar.entity.Share_23110345;
import vn.iotstar.repository.ShareRepository_23110345;

@Service
public class ShareServiceImpl_23110345 implements ShareService_23110345 {
    
    @Autowired
    private ShareRepository_23110345 shareRepository;
    
    @Override
    public long countByVideoId(String videold) {
        return shareRepository.countByVideold(videold);
    }
    
    @Override
    public Page<Share_23110345> findByVideoId(String videold, Pageable pageable) {
        return null; 
    }
    
    @Override
    public Share_23110345 save(Share_23110345 share) {
        return shareRepository.save(share);
    }
}