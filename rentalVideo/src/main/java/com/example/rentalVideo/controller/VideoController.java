package com.example.rentalVideo.controller;

import com.example.rentalVideo.entity.Video;
import com.example.rentalVideo.service.VideoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/videos")
public class VideoController {

    private final VideoService service;

    public VideoController(VideoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Video> browse() {
        return service.getAll();
    }

    @PostMapping
    public Video create(@RequestBody Video video) {
        return service.create(video);
    }

    @PutMapping("/{id}")
    public Video update(@PathVariable Long id, @RequestBody Video video) {
        return service.update(id, video);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
