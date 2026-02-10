package tn.esprit.iyed_mohamed_artic10.entities;

import jakarta.persistence.*;

@Entity
public class ProjectDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long detailsId;
    private Double budget;
    private String client;

    @OneToOne
    @JoinColumn(name = "project_id", unique = true)
    private Projects project;
}
