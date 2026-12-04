package se.jensenyh.practice.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("pageTitle", "Pokémon Battler");
        model.addAttribute("message", "Välkommen till din Pokédex!");
        model.addAttribute("topics", List.of(
                "Visa alla Pokémon",
                "Lägg till ny Pokémon",
                "Strida med din Pokémon",
                "Se statistik"
        ));
        return "home";
    }
}
