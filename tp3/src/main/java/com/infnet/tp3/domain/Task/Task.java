package com.infnet.tp3.domain.Task;

import com.infnet.tp3.domain.User.User;

import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

public final class Task {

    private final String title;
    private final String description;
    private final TaskStatus status;
    private final User responsible;
    private final List<WorkItem> workItems;

    public Task(String title,
                String description,
                TaskStatus status,
                User responsible) {

        this(title, description, status, responsible, List.of());
    }

    // Construtor privado completo (usado internamente para recriar objetos)
    private Task(String title,
                 String description,
                 TaskStatus status,
                 User responsible,
                 List<WorkItem> workItems) {

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Título da tarefa não pode ser vazio.");
        }

        this.title = title;
        this.description = description;
        this.status = Objects.requireNonNull(status, "Status não pode ser nulo.");
        this.responsible = responsible;

        // cópia defensiva
        this.workItems = workItems == null ? List.of() : List.copyOf(workItems);
    }

    public String title() {
        return title;
    }

    public String description() {
        return description;
    }

    public TaskStatus status() {
        return status;
    }

    public User responsible() {
        return responsible;
    }

    public List<WorkItem> workItems() {
        return Collections.unmodifiableList(workItems);
    }

    /**
     * Retorna uma nova Task com o responsável atualizado.
     */
    public Task assignResponsible(User newResponsible) {
        return new Task(this.title, this.description, this.status, newResponsible, this.workItems);
    }

    /**
     * Retorna uma nova Task com o status atualizado.
     */
    public Task changeStatus(TaskStatus newStatus) {
        return new Task(this.title, this.description, newStatus, this.responsible, this.workItems);
    }

    // Retorna nova Task com WorkItem adicionado
    public Task addWorkItem(WorkItem wi) {
        Objects.requireNonNull(wi, "WorkItem não pode ser nulo.");

        List<WorkItem> newList = new ArrayList<>(this.workItems);
        newList.add(wi);

        return new Task(this.title, this.description, this.status, this.responsible, newList);
    }

    // Retorna nova Task com WorkItem removido
    public Task removeWorkItem(WorkItem wi) {
        Objects.requireNonNull(wi, "WorkItem não pode ser nulo.");

        List<WorkItem> newList = new ArrayList<>(this.workItems);
        newList.remove(wi);

        return new Task(this.title, this.description, this.status, this.responsible, newList);
    }

    /**
     * Exibe os detalhes da Task.
     */
    public String details() {
        return """
            Tarefa: %s
            Descrição: %s
            Status: %s
            Responsável: %s
            Total de WorkItems: %d
            """.formatted(
                title,
                description,
                status,
                responsible != null ? responsible.name() : "Não atribuído",
                workItems.size()
        );
    }
}
