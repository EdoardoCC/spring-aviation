package fr.ugaritic.hellospring.springemp.controllers;

import fr.ugaritic.hellospring.springemp.models.Compagnie;
import fr.ugaritic.hellospring.springemp.repositories.CompagnieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AviationController {

    @Autowired
    private CompagnieRepository compagnieRepository;

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("compagnies", compagnieRepository.findAll());

        return "index";
    }

    @GetMapping("/compagnie/{id}")
    public String details(@PathVariable("id") String id, Model model) {

        Compagnie compagnie = compagnieRepository.findById(id).orElse(null);

        if (compagnie == null) {
            return "redirect:/";
        }

        model.addAttribute("compagnie", compagnie);
        return "details";
    }

    @GetMapping("/admin/compagnie/ajout")
    public String showAddForm(Model model) {
        model.addAttribute("compagnie", new Compagnie());
        return "add-compagnie";
    }

    @PostMapping("/admin/compagnie/save")
    public String saveCompagnie(@ModelAttribute("compagnie") Compagnie compagnie) {
        compagnieRepository.save(compagnie);
        return "redirect:/";
    }
}
