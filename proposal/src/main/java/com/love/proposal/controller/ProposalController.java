package com.love.proposal.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProposalController {

    @GetMapping("/")
    public String home() {
        return "redirect:/propose";
    }

    @GetMapping("/propose")
    public String propose() {
        return "proposal";
    }

    @GetMapping("/yes")
    public String yes() {
        return "yes";
    }

    @GetMapping("/no")
    public String no() {
        return "no";
    }
}

