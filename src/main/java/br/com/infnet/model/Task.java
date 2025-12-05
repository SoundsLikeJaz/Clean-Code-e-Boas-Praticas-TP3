package br.com.infnet.model;

import br.com.infnet.enums.TaskStatus;

public class Task {
    private int id;
    private final String titulo;
    private final String descricao;
    private final TaskStatus status;
    private final User responsavel;

    public Task(String titulo, String descricao, TaskStatus status, User responsavel) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.status = status;
        this.responsavel = responsavel;
    }

    public int getId() {
        return this.id;
    }

    public Task atribuirResponsavel(User responsavel) {
        return new Task(this.titulo, this.descricao, this.status, responsavel);
    }

    public Task alterarStatus(TaskStatus status) {
        return new Task(this.titulo, this.descricao, status, this.responsavel);
    }

    public String exibirDetalhes() {
        return String.format("%s - %s%nResponsável: %s - Status: %s",
                this.titulo, this.descricao,
                this.responsavel, this.status.getLabel());
    }
}
