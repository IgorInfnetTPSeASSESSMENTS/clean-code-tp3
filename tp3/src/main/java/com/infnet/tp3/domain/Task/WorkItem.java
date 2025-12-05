package com.infnet.tp3.domain.Task;

import java.math.BigDecimal;
import java.util.Objects;

public final class WorkItem {

    private final String id;
    private final String description;
    private final int effortPoints;
    private final BigDecimal estimatedCost;

    /**
     * Construtor imutável com validação.
     */
    public WorkItem(String id, String description, int effortPoints, BigDecimal estimatedCost) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("O ID do WorkItem não pode ser vazio.");
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("A descrição não pode ser vazia.");
        }

        if (effortPoints < 0) {
            throw new IllegalArgumentException("Os pontos de esforço não podem ser negativos.");
        }

        Objects.requireNonNull(estimatedCost, "O custo estimado não pode ser nulo.");

        if (estimatedCost.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O custo estimado não pode ser negativo.");
        }

        this.id = id;
        this.description = description;
        this.effortPoints = effortPoints;
        this.estimatedCost = estimatedCost;
    }

    public String id() {
        return id;
    }

    public String description() {
        return description;
    }

    public int effortPoints() {
        return effortPoints;
    }

    public BigDecimal estimatedCost() {
        return estimatedCost;
    }

    /**
     * Retorna um novo WorkItem com custo atualizado.
     * O objeto atual permanece intocado.
     */
    public WorkItem updateCost(BigDecimal newCost) {
        Objects.requireNonNull(newCost, "O novo custo não pode ser nulo.");

        if (newCost.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O novo custo não pode ser negativo.");
        }

        return new WorkItem(this.id, this.description, this.effortPoints, newCost);
    }

    /**
     * Retorna um novo WorkItem com effortPoints atualizado.
     */
    public WorkItem updateEffort(int newEffort) {
        if (newEffort < 0) {
            throw new IllegalArgumentException("O esforço não pode ser negativo.");
        }

        return new WorkItem(this.id, this.description, newEffort, this.estimatedCost);
    }

    /**
     * Retorna um novo WorkItem com descrição atualizada.
     */
    public WorkItem updateDescription(String newDescription) {
        if (newDescription == null || newDescription.isBlank()) {
            throw new IllegalArgumentException("A nova descrição não pode ser vazia.");
        }

        return new WorkItem(this.id, newDescription, this.effortPoints, this.estimatedCost);
    }

    public String details() {
        return "WorkItem{id='%s', descrição='%s', effort=%d, custo=%s}"
                .formatted(id, description, effortPoints, estimatedCost);
    }
}

