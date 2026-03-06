package fr.ugaritic.hellospring.springemp.controllers;

import fr.ugaritic.hellospring.springemp.models.Compagnie;
import fr.ugaritic.hellospring.springemp.repositories.CompagnieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compagnies")
public class CompagnieRestController {

    @Autowired
    private CompagnieRepository compagnieRepository;

    @GetMapping("/")
    public List<Compagnie> getAll() {
        return compagnieRepository.findAll();
    }

    @GetMapping("/{id}")
    public Compagnie getOne(@PathVariable String id) {
        return compagnieRepository.findById(id).orElse(null);
    }
}