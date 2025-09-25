package vn.iotstar.Service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import vn.iotstar.Service.VideoService_23110345;
import vn.iotstar.entity.Video_23110345;
import vn.iotstar.repository.VideoRepository_23110345;

@Service
public class VideoServiceImpl_23110345 implements VideoService_23110345 {

    @Autowired
    private VideoRepository_23110345 videoRepository;

    @Override
    public Video_23110345 save(Video_23110345 video) {
        return videoRepository.save(video);
    }

    @Override
    public Optional<Video_23110345> findById(String videold) {
        return videoRepository.findById(videold);
    }

    @Override
    public void deleteById(String videold) {
        videoRepository.deleteById(videold);
    }

    @Override
    public boolean existsById(String videold) {
        return videoRepository.existsById(videold);
    }

    @Override
    public Page<Video_23110345> findAll(Pageable pageable) {
        return videoRepository.findAll(pageable);
    }

    @Override
    public Page<Video_23110345> findByActive(Boolean active, Pageable pageable) {
        return videoRepository.findByActive(active, pageable);
    }

    @Override
    public Page<Video_23110345> findByCategoryId(int categoryId, Pageable pageable) {
        return videoRepository.findByCategoryId(categoryId, pageable);
    }

    @Override
    public Page<Video_23110345> findByTitleContaining(String title, Pageable pageable) {
        return videoRepository.findByTitleContainingIgnoreCase(title, pageable);
    }

    @Override
    public Page<Video_23110345> findByTitleContainingAndActive(String title, Boolean active, Pageable pageable) {
        return videoRepository.findByTitleContainingIgnoreCaseAndActive(title, active, pageable);
    }

    @Override
    public long count() {
        return videoRepository.count();
    }

    @Override
    public long countByActive(Boolean active) {
        return videoRepository.countByActive(active);
    }

    @Override
    public void incrementViews(String videold) {
        Optional<Video_23110345> videoOpt = videoRepository.findById(videold);
        if (videoOpt.isPresent()) {
            Video_23110345 video = videoOpt.get();
            video.setViews(video.getViews() != null ? video.getViews() + 1 : 1);
            videoRepository.save(video);
        }
    }

    @Override
    public Video_23110345 toggleActive(String videold) {
        Optional<Video_23110345> videoOpt = videoRepository.findById(videold);
        if (videoOpt.isPresent()) {
            Video_23110345 video = videoOpt.get();
            video.setActive(!video.getActive());
            return videoRepository.save(video);
        }
        return null;
    }
}