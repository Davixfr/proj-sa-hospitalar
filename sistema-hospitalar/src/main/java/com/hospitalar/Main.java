package com.hospitalar;

import com.hospitalar.view.InternacaoView;
import com.hospitalar.view.LeitoView;
import com.hospitalar.view.MedicoView;
import com.hospitalar.view.PacienteView;

public class Main {
    public static void main(String[] args) {

        PacienteView viewPaciente = new PacienteView();
        MedicoView viewMedico = new MedicoView();
        LeitoView viewLeito = new LeitoView();
        InternacaoView viewInternacao = new InternacaoView();
        viewInternacao.exibirMenu();
    }
}