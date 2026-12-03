/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ricardobegali.modelo.entidade;

/**
 *
 * @author 17891291683
 */
public class AgendamentoServico {

    private Integer codAgendamentoServico;
    private Integer codAgendamento;
    private Servico servico = new Servico(); //criar objServico
    private Double preco;
    private String descricaoPersonalizada; //preenchido pelo cliente somente quando servico = Corte Personalizado

    public Integer getCodAgendamentoServico() {
        return codAgendamentoServico;
    }

    public void setCodAgendamentoServico(Integer codAgendamentoServico) {
        this.codAgendamentoServico = codAgendamentoServico;
    }

    public Integer getCodAgendamento() {
        return codAgendamento;
    }

    public void setCodAgendamento(Integer codAgendamento) {
        this.codAgendamento = codAgendamento;
    }

    public Servico getServico() {
        return servico;
    }

    public void setServico(Servico servico) {
        this.servico = servico;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public String getDescricaoPersonalizada() {
        return descricaoPersonalizada;
    }

    public void setDescricaoPersonalizada(String descricaoPersonalizada) {
        this.descricaoPersonalizada = descricaoPersonalizada;
    }

    public boolean isCortePersonalizado() {
        return servico != null && servico.getCodigoServico() != null && servico.getCodigoServico() == 0;
    }
}
