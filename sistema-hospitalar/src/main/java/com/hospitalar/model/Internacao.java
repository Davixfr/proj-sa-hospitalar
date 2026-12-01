package com.hospitalar.model;

import java.time.LocalDate;

public class Internacao {
    private Integer id;
    private Integer id_paciente;
    private Integer id_medico;
    private Integer id_leito;
    private LocalDate dataEntrada;
    private LocalDate dataAlta;
    
    public Internacao() {
    }

    public Internacao(Integer id_paciente, Integer id_medico, Integer id_leito) {
        this.id_paciente = id_paciente;
        this.id_medico = id_medico;
        this.id_leito = id_leito;
    }
    
    public Internacao(Integer id_paciente, Integer id_medico, Integer id_leito, LocalDate dataEntrada) {
        this.id_paciente = id_paciente;
        this.id_medico = id_medico;
        this.id_leito = id_leito;
        this.dataEntrada = dataEntrada;
        this.dataAlta = null;
    }

    public Internacao(Integer id, Integer id_paciente, Integer id_medico, Integer id_leito) {
        this.id = id;
        this.id_paciente = id_paciente;
        this.id_medico = id_medico;
        this.id_leito = id_leito;
    }

    public Internacao(Integer id, Integer id_paciente, Integer id_medico, Integer id_leito, LocalDate dataEntrada) {
        this.id = id;
        this.id_paciente = id_paciente;
        this.id_medico = id_medico;
        this.id_leito = id_leito;
        this.dataEntrada = dataEntrada;
        this.dataAlta = null;
    }



    public Internacao(Integer id, Integer id_paciente, Integer id_medico, Integer id_leito, LocalDate dataEntrada,
            LocalDate dataAlta) {
        this.id = id;
        this.id_paciente = id_paciente;
        this.id_medico = id_medico;
        this.id_leito = id_leito;
        this.dataEntrada = dataEntrada;
        this.dataAlta = dataAlta;
    }



    public Integer getId() {
        return id;
    }

    public Integer getId_paciente() {
        return id_paciente;
    }

    public Integer getId_medico() {
        return id_medico;
    }

    public Integer getId_leito() {
        return id_leito;
    }

    public LocalDate getDataEntrada() {
        return dataEntrada;
    }

    public LocalDate getDataAlta() {
        return dataAlta;
    }

    public void setId(Integer id) {
        this.id = id;
    }


    @Override
    public String toString() {
    return id + " - " + id_paciente + " - " + id_medico + " - " + id_leito + " - " + dataEntrada + " - " + dataAlta;
    }
    
}
