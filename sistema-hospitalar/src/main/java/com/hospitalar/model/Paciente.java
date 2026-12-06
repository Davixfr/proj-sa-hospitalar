package com.hospitalar.model;

import java.time.LocalDate;

public class Paciente {
    private Integer id;
    private String nome;
    private String cpf;
    private LocalDate dataNascimento;

    public Paciente() {
    }
    
    public Paciente(String nome, String cpf, LocalDate dataNascimento) {
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    public Paciente(Integer id, String nome, String cpf, LocalDate dataNascimento) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    public Integer getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getCpfMascarado() {
        if (cpf == null) return "";
        String digitos = cpf.replaceAll("\\D", "");
        if (digitos.length() != 11) {
            return "***";
        }
        return "***." + digitos.substring(3, 6) + "." + digitos.substring(6, 9) + "-**";
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setId(Integer id) {
        this.id = id;
    }
    
    @Override
    public String toString() {
    return getCpfMascarado() + " - " + nome + " - " + dataNascimento;
    }

}
