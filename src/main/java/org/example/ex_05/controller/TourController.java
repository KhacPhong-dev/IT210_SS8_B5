package org.example.ex_05.controller;

import jakarta.validation.Valid;
import org.example.ex_05.model.dto.TourDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tour")
public class TourController {

    @GetMapping("/create")
    public String showForm(Model model) {
        model.addAttribute("tour", new TourDto());
        return "create-tour";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("tour") TourDto dto,
                         BindingResult result) {

        if (result.hasErrors()) {
            return "create-tour";
        }

        return "redirect:/tour/success";
    }

    @GetMapping("/success")
    public String success() {
        return "success";
    }
}

