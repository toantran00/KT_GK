package vn.iotstar.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import vn.iotstar.entity.Share_23110345;

public interface ShareService_23110345 {
    long countByVideoId(String videold);
    Page<Share_23110345> findByVideoId(String videold, Pageable pageable);
    Share_23110345 save(Share_23110345 share);
}