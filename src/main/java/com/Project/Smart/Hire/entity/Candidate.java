package com.Project.Smart.Hire.entity;

import jakarta.persistence.*;

@Entity
public class Candidate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int candidateId;

    @Column(name = "candidate_name") // maps to DB column
    private String candidateName;

    private String email;

    public int getCandidateId() {

        return candidateId;
    }

    public void setCandidateId(int candidateId) {

        this.candidateId = candidateId;
    }

    public String getCandidateName() {

        return candidateName;
    }

    public void setCandidateName(String candidateName) {

        this.candidateName = candidateName;
    }

    public String getEmail() {

        return email;
    }

    public void setEmail(String email) {

        this.email = email;
    }
}