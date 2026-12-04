package com.classes.DTO;

public class Veiculo {

    private int codigo;
    private String identificacao;
    private Equipe equipe;

    public Veiculo() {

    }

    public Veiculo(int codigo) {
        setCodigo(codigo);
    }

    public Veiculo(String identificacao, Equipe equipe) {
        setIdentificacao(identificacao);
        setEquipe(equipe);
    }

    public Veiculo(int codigo, String identificacao, Equipe equipe) {
        setCodigo(codigo);
        setIdentificacao(identificacao);
        setEquipe(equipe);
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getIdentificacao() {
        return identificacao;
    }

    public void setIdentificacao(String identificacao) {
        this.identificacao = identificacao;
    }

    public Equipe getEquipe() {
        return equipe;
    }

    public void setEquipe(Equipe equipe) {
        this.equipe = equipe;
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("Veiculo [codigo=");
        builder.append(codigo);
        builder.append(", identificacao=");
        builder.append(identificacao);
        builder.append(", equipe=");
        builder.append(equipe);
        builder.append("]");

        return builder.toString();
    }
}