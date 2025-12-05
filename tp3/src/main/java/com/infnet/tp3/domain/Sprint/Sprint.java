package com.infnet.tp3.domain.Sprint;

import com.infnet.tp3.domain.Task.Task;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

public final class Sprint {

    private final String name;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final List<Task> tasks;

    public Sprint(String name, LocalDate startDate, LocalDate endDate, List<Task> tasks) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("O nome da sprint não pode ser vazio.");
        }
        Objects.requireNonNull(startDate, "A data de início não pode ser nula.");
        Objects.requireNonNull(endDate, "A data de fim não pode ser nula.");

        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("A data de fim não pode ser anterior à data de início.");
        }

        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;

        // Cópia defensiva: garante imutabilidade da lista interna de tarefas.
        this.tasks = tasks == null ? List.of() : List.copyOf(tasks);
    }

    public String name() {
        return name;
    }

    public LocalDate startDate() {
        return startDate;
    }

    public LocalDate endDate() {
        return endDate;
    }

    /**
     * Retorna uma lista imutável das tarefas.
     */
    public List<Task> tasks() {
        return Collections.unmodifiableList(tasks);
    }

    /**
     * Retorna uma nova Sprint com a nova tarefa adicionada.
     * Como a classe é imutável, nunca modificamos a instância atual.
     */
    public Sprint addTask(Task task) {
        Objects.requireNonNull(task, "A tarefa não pode ser nula.");

        List<Task> newTasks = new ArrayList<>(this.tasks);
        newTasks.add(task);

        return new Sprint(this.name, this.startDate, this.endDate, newTasks);
    }

    /**
     * Retorna uma nova Sprint com a tarefa removida.
     */
    public Sprint removeTask(Task task) {
        Objects.requireNonNull(task, "A tarefa não pode ser nula.");

        List<Task> newTasks = new ArrayList<>(this.tasks);
        newTasks.remove(task);

        return new Sprint(this.name, this.startDate, this.endDate, newTasks);
    }

    /**
     * Retorna informações da sprint em formato readable.
     */
    public String details() {
        return """
            Sprint: %s
            Início: %s
            Fim: %s
            Total de Tarefas: %d
            """.formatted(
                name,
                startDate,
                endDate,
                tasks.size()
        );
    }
}

