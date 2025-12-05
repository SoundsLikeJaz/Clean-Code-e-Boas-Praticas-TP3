package br.com.infnet.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Sprint {
    private int id;
    private final String nome;
    private final LocalDate dataInicio;
    private final LocalDate dataFim;
    private final List<Task> tarefas;

    public Sprint(String nome, LocalDate dataInicio, LocalDate dataFim, List<Task> tarefas) {
        this.nome = nome;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.tarefas = List.copyOf(tarefas);
    }

    public int getId() {
        return this.id;
    }

    public Sprint adicionarTarefa(Task tarefa) {
        List<Task> tarefas = new ArrayList<>(this.tarefas);
        tarefas.add(tarefa);
        return new Sprint(this.nome, this.dataInicio, this.dataFim, tarefas);
    }

    public Sprint removerTarefa(int tarefaId) {
        List<Task> tarefas = this.tarefas.stream()
                .filter(tarefa -> tarefa.getId() != tarefaId)
                .collect(Collectors.toList());
        return new Sprint(this.nome, this.dataInicio, this.dataFim, tarefas);
    }

    public String listarTarefas() {
        return tarefas.stream()
                .map(Task::exibirDetalhes)
                .collect(Collectors.joining("\n"));
    }

    @Override
    public String toString() {
        return String.format("Sprint %s: de %s à %s%n%s",
                nome, dataInicio, dataFim, listarTarefas());
    }
}
