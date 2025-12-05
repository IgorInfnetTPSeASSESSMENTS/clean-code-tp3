package com.infnet.tp3.domain.Project;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * Usado para auditoria, histórico e rastreabilidade.
 */
public final class ProjectRecord {

    private final UUID id;
    private final String description;
    private final int projectValue;
    private final BigDecimal financialImpact;
    private final LocalDateTime createdAt;

    public ProjectRecord(UUID id,
                         String description,
                         int projectValue,
                         BigDecimal financialImpact,
                         LocalDateTime createdAt) {

        Objects.requireNonNull(id, "O ID do registro não pode ser nulo.");
        Objects.requireNonNull(description, "A descrição não pode ser nula.");
        Objects.requireNonNull(financialImpact, "O valor financeiro não pode ser nulo.");
        Objects.requireNonNull(createdAt, "A data de criação não pode ser nula.");

        if (description.isBlank()) {
            throw new IllegalArgumentException("A descrição do registro não pode ser vazia.");
        }
        if (projectValue < 0) {
            throw new IllegalArgumentException("O valor numérico do projeto não pode ser negativo.");
        }
        if (financialImpact.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O impacto financeiro não pode ser negativo.");
        }

        this.id = id;
        this.description = description;
        this.projectValue = projectValue;
        this.financialImpact = financialImpact;
        this.createdAt = createdAt;
    }

    public UUID id() {
        return id;
    }

    public String description() {
        return description;
    }

    public int projectValue() {
        return projectValue;
    }

    public BigDecimal financialImpact() {
        return financialImpact;
    }

    public LocalDateTime createdAt() {
        return createdAt;
    }

    public String details() {
        return """
            ProjectRecord {
                id=%s,
                description='%s',
                projectValue=%d,
                financialImpact=%s,
                createdAt=%s
            }
            """.formatted(
                id,
                description,
                projectValue,
                financialImpact,
                createdAt
        );
    }
}

