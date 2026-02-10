package tn.esprit.iyed_mohamed_artic10.entities;

import jakarta.persistence.*;
import tn.esprit.iyed_mohamed_artic10.Enum.Skills;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Agents {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long agentsId;
    private String name;

    @ElementCollection(targetClass = Skills.class, fetch = FetchType.LAZY)
    @CollectionTable(name = "agents_skills", joinColumns = @JoinColumn(name = "agents_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "skill")
    private Set<Skills> skills = new HashSet<>();

    private Boolean available;

    @OneToMany(mappedBy = "assignedAgent")
    private Collection<Calls> calls = new ArrayList<>();

    @ManyToMany
    @JoinTable(
            name = "agent_projects",
            joinColumns = @JoinColumn(name = "agent_id"),
            inverseJoinColumns = @JoinColumn(name = "project_id")
    )
    private Set<Projects> projects = new HashSet<>();
}
