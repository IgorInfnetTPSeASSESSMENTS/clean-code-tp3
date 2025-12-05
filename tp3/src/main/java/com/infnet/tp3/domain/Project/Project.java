package com.infnet.tp3.domain.Project;

import com.infnet.tp3.domain.Sprint.Sprint;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

public final class Project {

    private final UUID id;
    private final String name;
    private final List<Sprint> sprints;
    private final List<ProjectRecord> history;

    public Project(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nome do projeto não pode ser vazio.");
        }

        this.id = UUID.randomUUID();
        this.name = name;
        this.sprints = List.of();

        this.history = List.of(new ProjectRecord(
                UUID.randomUUID(),
                "Projeto criado",
                0,
                BigDecimal.ZERO,
                LocalDateTime.now()
        ));
    }

    private Project(UUID id, String name, List<Sprint> sprints, List<ProjectRecord> history) {
        this.id = id;
        this.name = name;
        this.sprints = List.copyOf(sprints);
        this.history = List.copyOf(history);
    }

    public String name() {
        return name;
    }

    public List<Sprint> sprints() {
        return Collections.unmodifiableList(sprints);
    }

    public List<ProjectRecord> history() {
        return Collections.unmodifiableList(history);
    }

    public Project addSprint(Sprint sprint) {
        Objects.requireNonNull(sprint, "Sprint não pode ser nula.");

        List<Sprint> newSprints = new ArrayList<>(this.sprints);
        newSprints.add(sprint);

        List<ProjectRecord> newHistory = new ArrayList<>(this.history);
        newHistory.add(
                new ProjectRecord(
                        UUID.randomUUID(),
                        "Sprint adicionada: " + sprint.name(),
                        newSprints.size(),
                        BigDecimal.ZERO,
                        LocalDateTime.now()
                )
        );

        return new Project(this.id, this.name, newSprints, newHistory);
    }
}

