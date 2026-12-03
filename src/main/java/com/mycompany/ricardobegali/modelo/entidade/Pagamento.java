package com.mycompany.ricardobegali.modelo.entidade;

public class Pagamento {

    private Integer codPagamento;
    private String tipoPagamento;
    private Venda venda = new Venda();
    private Cliente cliente = new Cliente();
    private Funcionario funcionario = new Funcionario();

    public Integer getCodPagamento() {
        return codPagamento;
    }

    public void setCodPagamento(Integer codPagamento) {
        this.codPagamento = codPagamento;
    }

    public String getTipoPagamento() {
        return tipoPagamento;
    }

    public void setTipoPagamento(String tipoPagamento) {
        this.tipoPagamento = tipoPagamento;
    }

    public Venda getVenda() {
        return venda;
    }

    public void setVenda(Venda venda) {
        this.venda = venda;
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

    @Override
    public String toString() {
        return "Pagamento{" + "codPagamento=" + codPagamento + ", tipoPagamento=" + tipoPagamento + ", venda=" + venda.getCodVenda() + ", cliente=" + cliente.getCodigoCliente() + ", funcionario=" + funcionario.getCodFuncionario() + '}';
    }
}
