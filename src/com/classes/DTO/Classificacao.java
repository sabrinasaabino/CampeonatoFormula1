package com.classes.DTO;

public class Classificacao {

    private int codigo;
    private String nome;
    private int pontos;
    private int vitorias;
    private int podios;
    private int abandonos;

    public Classificacao() {

    }

    public Classificacao(int codigo, String nome) {
        setCodigo(codigo);
        setNome(nome);
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getPontos() {
        return pontos;
    }

    public void setPontos(int pontos) {
        this.pontos = pontos;
    }

    public int getVitorias() {
        return vitorias;
    }

    public void setVitorias(int vitorias) {
        this.vitorias = vitorias;
    }

    public int getPodios() {
        return podios;
    }

    public void setPodios(int podios) {
        this.podios = podios;
    }

    public int getAbandonos() {
        return abandonos;
    }

    public void setAbandonos(int abandonos) {
        this.abandonos = abandonos;
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("Classificacao [codigo=");
        builder.append(codigo);
        builder.append(", nome=");
        builder.append(nome);
        builder.append(", pontos=");
        builder.append(pontos);
        builder.append(", vitorias=");
        builder.append(vitorias);
        builder.append(", podios=");
        builder.append(podios);
        builder.append(", abandonos=");
        builder.append(abandonos);
        builder.append("]");

        return builder.toString();
    }
}