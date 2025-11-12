package com.voting.controller;

import com.voting.entity.Candidate;
import com.voting.service.CandidateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {
    
    @Autowired
    private CandidateService candidateService;
    
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("candidates", candidateService.getAllCandidates());
        return "admin/dashboard";
    }
    
    @PostMapping("/add-candidate")
    public String addCandidate(@RequestParam String name, @RequestParam String party) {
        candidateService.addCandidate(name, party);
        return "redirect:/admin/dashboard";
    }
    
    @PostMapping("/remove-candidate/{id}")
    public String removeCandidate(@PathVariable Long id) {
        candidateService.removeCandidate(id);
        return "redirect:/admin/dashboard";
    }
    
    @GetMapping("/results")
    public String results(Model model) {
        List<Candidate> candidates = candidateService.getAllCandidates();
        // Sort candidates by vote count in descending order
        candidates.sort((a, b) -> Integer.compare(b.getVoteCount(), a.getVoteCount()));
        
        // Calculate total votes
        int totalVotes = candidates.stream().mapToInt(Candidate::getVoteCount).sum();
        
        model.addAttribute("candidates", candidates);
        model.addAttribute("totalVotes", totalVotes);
        return "admin/results";
    }
}