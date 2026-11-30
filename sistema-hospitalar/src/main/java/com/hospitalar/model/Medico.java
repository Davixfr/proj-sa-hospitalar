package com.hospitalar.model;

public class Medico {
    private Integer id;
    private String nome;
    private String crm;
    private String especialidade;

    public Medico() {
    }

    public Medico(String nome, String crm, String especialidade) {
        this.nome = nome;
        this.crm = crm;
        this.especialidade = especialidade;
    }

    public Medico(Integer id, String nome, String crm, String especialidade) {
        this.id = id;
        this.nome = nome;
        this.crm = crm;
        this.especialidade = especialidade;
    }

    public Integer getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCrm() {
        return crm;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setId(Integer id) {
        this.id = id;
    }
      
    @Override
    public String toString() {
    return id + " - " + nome + " - " + crm + " - " + especialidade;
    }
}
