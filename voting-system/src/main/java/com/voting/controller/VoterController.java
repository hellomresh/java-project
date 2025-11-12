package com.voting.controller;

import com.voting.entity.User;
import com.voting.service.CandidateService;
import com.voting.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/voter")
public class VoterController {
    
    @Autowired
    private CandidateService candidateService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/dashboard")
    public String dashboard(Model model, Authentication auth) {
        User user = userService.findByUsername(auth.getName());
        model.addAttribute("candidates", candidateService.getAllCandidates());
        model.addAttribute("hasVoted", user.isHasVoted());
        return "voter/dashboard";
    }
    
    @PostMapping("/vote/{candidateId}")
    public String vote(@PathVariable Long candidateId, Authentication auth, Model model) {
        User user = userService.findByUsername(auth.getName());
        if (!user.isHasVoted()) {
            candidateService.vote(candidateId);
            userService.markAsVoted(user);
            model.addAttribute("message", "Vote cast successfully!");
        }
        return "redirect:/voter/dashboard";
    }
}