package tn.esprit.iyed_mohamed_artic10.entities;

import jakarta.persistence.*;
import tn.esprit.iyed_mohamed_artic10.Enum.Skills;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Entity
public class AiSystems {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long aiSystemsId;
    private String type;
    private Boolean available;

    @ElementCollection(targetClass = Skills.class, fetch = FetchType.LAZY)
    @CollectionTable(name = "ai_systems_skills", joinColumns = @JoinColumn(name = "ai_systems_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "skill")
    private Set<Skills> skills = new HashSet<>();

    @OneToMany(mappedBy = "assignedAiSystem")
    private Collection<Calls> calls = new ArrayList<>();
}
