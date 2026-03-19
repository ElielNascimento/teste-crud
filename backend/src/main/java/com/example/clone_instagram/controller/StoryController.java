package com.example.clone_instagram.controller;

import com.example.clone_instagram.model.Story;
import com.example.clone_instagram.model.StoryInfo;
import com.example.clone_instagram.service.StoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/stories")
public class StoryController {
    @Autowired
    private StoryService service;

    @GetMapping
    public List<Story> listarTodos() {
        return service.listarTodos();
    }

    @PostMapping
    public Story criar(@RequestBody Story s) {
        return service.criar(s);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
