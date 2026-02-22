package com.example.rentalVideo.service;

import com.example.rentalVideo.entity.Video;
import com.example.rentalVideo.exception.ResourceNotFoundException;
import com.example.rentalVideo.reporsitory.VideoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VideoService {

    private final VideoRepository repo;

    public VideoService(VideoRepository repo) {
        this.repo = repo;
    }

    public List<Video> getAll() {
        return repo.findAll();
    }

    public Video create(Video video) {
        return repo.save(video);
    }

    public Video update(Long id, Video updated) {
        Video video = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Video not found"));

        video.setTitle(updated.getTitle());
        video.setDirector(updated.getDirector());
        video.setGenre(updated.getGenre());

        return repo.save(video);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
