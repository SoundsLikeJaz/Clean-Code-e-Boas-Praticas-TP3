package br.com.infnet.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Project {
    private final String nome;
    private final String descricao;
    private final List<Sprint> sprints;

    public Project(String nome, String descricao, List<Sprint> sprints) {
        this.nome = nome;
        this.descricao = descricao;
        this.sprints = List.copyOf(sprints);
    }

    public Project adicionarSprint(Sprint sprint) {
        List<Sprint> sprints = new ArrayList<>(this.sprints);
        sprints.add(sprint);
        return new Project(this.nome, this.descricao, sprints);
    }

    public Project removerSprint(int id) {
        List<Sprint> sprints = this.sprints
                .stream()
                .filter(sprint -> sprint.getId() != id)
                .collect(Collectors.toList());

        return new Project(this.nome, this.descricao, sprints);
    }

    public String listarSprints() {
        return sprints.stream()
                .map(Sprint::toString)
                .collect(Collectors.joining("\n"));
    }
}
