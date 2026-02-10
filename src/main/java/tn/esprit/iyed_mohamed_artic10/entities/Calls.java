package tn.esprit.iyed_mohamed_artic10.entities;

import jakarta.persistence.*;
import tn.esprit.iyed_mohamed_artic10.Enum.CallStatus;
import tn.esprit.iyed_mohamed_artic10.Enum.Skills;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Calls {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long callsId;
    private LocalDateTime callsDateTime;
    private String phoneNumber;

    @ElementCollection(targetClass = Skills.class, fetch = FetchType.LAZY)
    @CollectionTable(name = "calls_required_skills", joinColumns = @JoinColumn(name = "calls_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "skill")
    private Set<Skills> requiredSkills = new HashSet<>();

    @Enumerated(EnumType.STRING)
    private CallStatus status;

    @ManyToOne
    @JoinColumn(name = "assigned_agent_id")
    private Agents assignedAgent;

    @ManyToOne
    @JoinColumn(name = "assigned_ai_system_id")
    private AiSystems assignedAiSystem;
}
