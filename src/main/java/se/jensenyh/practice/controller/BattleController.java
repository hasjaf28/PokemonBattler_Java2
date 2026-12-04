package se.jensenyh.practice.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;


@Controller
public class BattleController {

    @GetMapping("/battle")
    public String battle(Model model) {
        model.addAttribute("pageTitle", "Strid");
        model.addAttribute("message", "Välj en Pokémon och gör dig redo för strid!");
        return "battle";
    }
}
