/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ricardobegali.modelo.entidade;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author 17891291683
 */
public class Agendamento {

    private Integer codAgendamento;
    private LocalDateTime dataHoraInicio;
    private LocalDateTime dataHoraFim;
    private String status;

    private Cliente cliente = new Cliente(); //criar objCliente
    private Funcionario funcionario = new Funcionario(); //criar objFuncionario

    private List<AgendamentoServico> servicos = new ArrayList<>(); //servicos lancados neste agendamento (nao persistido diretamente)

    public Integer getCodAgendamento() {
        return codAgendamento;
    }

    public void setCodAgendamento(Integer codAgendamento) {
        this.codAgendamento = codAgendamento;
    }

    public LocalDateTime getDataHoraInicio() {
        return dataHoraInicio;
    }

    public void setDataHoraInicio(LocalDateTime dataHoraInicio) {
        this.dataHoraInicio = dataHoraInicio;
    }

    public LocalDateTime getDataHoraFim() {
        return dataHoraFim;
    }

    public void setDataHoraFim(LocalDateTime dataHoraFim) {
        this.dataHoraFim = dataHoraFim;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    public List<AgendamentoServico> getServicos() {
        return servicos;
    }

    public void setServicos(List<AgendamentoServico> servicos) {
        this.servicos = servicos;
    }

    public Double getValorTotal() {
        double total = 0.0;
        for (AgendamentoServico item : servicos) {
            if (item.getPreco() != null) {
                total += item.getPreco();
            }
        }
        return total;
    }

    public String getDataHoraInicioFormatada() {
        if (dataHoraInicio == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return dataHoraInicio.format(formatter);
    }

    public String getDataHoraFimFormatada() {
        if (dataHoraFim == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return dataHoraFim.format(formatter);
    }
}
