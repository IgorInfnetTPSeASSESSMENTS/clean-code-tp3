package com.infnet.tp3;

import com.infnet.tp3.domain.Task.WorkItem;
import com.infnet.tp3.domain.Task.Task;
import com.infnet.tp3.domain.Task.TaskStatus;
import com.infnet.tp3.domain.User.User;
import com.infnet.tp3.domain.Sprint.Sprint;
import com.infnet.tp3.domain.Project.Project;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Component
public class Run implements CommandLineRunner {

    @Override
    public void run(String... args) {

        // Criar usuários
        User dev = new User("Igor", "igor@email.com", "Dev");
        User po = new User("Raquel", "raquel@email.com", "PO");

        // Criar WorkItems
        WorkItem wi1 = new WorkItem("WI-1", "Levantamento inicial", 5, new BigDecimal(3));
        WorkItem wi2 = new WorkItem("WI-2", "Codificação da rota /users", 8, new BigDecimal(7));
        WorkItem wi3 = new WorkItem("WI-3", "Escrever testes JUnit", 4, new BigDecimal(4));

        // Criar Tasks e adicionar WorkItems
        Task taskA = new Task("Criar API", "Implementação da API REST", TaskStatus.TODO, dev)
                .addWorkItem(wi1)
                .addWorkItem(wi2);

        Task taskB = new Task("Testar API", "Testes unitários", TaskStatus.TODO, po)
                .addWorkItem(wi3);

        // Criar Sprint e adicionar Tasks
        Sprint sprint1 = new Sprint("Sprint 1", LocalDate.now(), LocalDate.of(2026, 10, 5), List.of())
                .addTask(taskA)
                .addTask(taskB);

        // Criar Project e adicionar Sprint
        Project project = new Project("Projeto TP3")
                .addSprint(sprint1); // Ao adicionar, ProjectRecord é criado automaticamente

        // Exibir informações do projeto
        System.out.println("===== Detalhes do Projeto =====");
        System.out.println("Nome: " + project.name());
        System.out.println("Sprints: " + project.sprints().size());

        System.out.println("\n===== Histórico do Projeto (ProjectRecord automático) =====");
        project.history().forEach(pr -> System.out.println(pr.details()));

        // Detalhar Sprints e Tasks
        project.sprints().forEach(Run::imprimirDetalhesSprint);
    }

    private static void imprimirDetalhesSprint(Sprint sprint) {
        System.out.println("\n==== Sprint: " + sprint.name() + " ====");
        System.out.println(sprint.details());

        sprint.tasks().forEach(task -> {
            System.out.println("-- Task: " + task.title() + " --");
            System.out.println(task.details());

            task.workItems().forEach(wi -> {
                System.out.println("   * WorkItem: ");
                System.out.println("     " + wi.details());
            });
        });
    }
}
