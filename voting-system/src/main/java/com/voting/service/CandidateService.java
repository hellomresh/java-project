package com.voting.service;

import com.voting.entity.Candidate;
import com.voting.repository.CandidateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CandidateService {
    
    @Autowired
    private CandidateRepository candidateRepository;
    
    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }
    
    public Candidate addCandidate(String name, String party) {
        return candidateRepository.save(new Candidate(name, party));
    }
    
    public void removeCandidate(Long id) {
        candidateRepository.deleteById(id);
    }
    
    public void vote(Long candidateId) {
        Candidate candidate = candidateRepository.findById(candidateId).orElse(null);
        if (candidate != null) {
            candidate.setVoteCount(candidate.getVoteCount() + 1);
            candidateRepository.save(candidate);
        }
    }
}