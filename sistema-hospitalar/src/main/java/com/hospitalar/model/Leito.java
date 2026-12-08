package com.hospitalar.model;

public class Leito {
    private Integer id;
    private String numeroQuarto;
    private String tipo;
    private boolean ocupado;


    public Leito() {
    }

    public Leito(Integer id, boolean ocupado) {
        this.id = id;
        this.ocupado = ocupado;
    }

    public Leito(String numeroQuarto, String tipo) {
        this.numeroQuarto = numeroQuarto;
        this.tipo = tipo;
        this.ocupado = false;
    }

    public Leito(String numeroQuarto, String tipo, boolean ocupado) {
        this.numeroQuarto = numeroQuarto;
        this.tipo = tipo;
        this.ocupado = ocupado;
    }

    public Leito(Integer id, String numeroQuarto, String tipo) {
        this.id = id;
        this.numeroQuarto = numeroQuarto;
        this.tipo = tipo;
    }

    public Leito(Integer id, String numeroQuarto, String tipo, boolean ocupado) {
        this.id = id;
        this.numeroQuarto = numeroQuarto;
        this.tipo = tipo;
        this.ocupado = ocupado;
    }

    public Integer getId() {
        return id;
    }

    public String getNumeroQuarto() {
        return numeroQuarto;
    }

    public String getTipo() {
        return tipo;
    }

    public void setOcupado(boolean ocupado) {
        this.ocupado = ocupado;
    }

    public boolean isOcupado() {
        return ocupado;
    }

    public void setId(Integer id) {
        this.id = id;
    }


    @Override
    public String toString() {
        String status = ocupado ? "\u001B[31mOcupado\u001B[0m" : "\u001B[32mLivre\u001B[0m";
        return numeroQuarto + " - " + tipo + " - " + status;
    }

    
}
