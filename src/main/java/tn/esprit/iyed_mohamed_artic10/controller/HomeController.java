package tn.esprit.iyed_mohamed_artic10.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

    @GetMapping("/")
    @ResponseBody
    public String home() {
        return "<h1>AI Call Center - Iyed Mohamed</h1>" +
                "<p>Application démarrée avec succès.</p>" +
                "<p>Base de données MySQL (my_db) connectée.</p>";
    }
}
