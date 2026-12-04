package com.classes.DTO;

public class Campeonato {

    private int codigo;
    private String descricao;
    private int temporada;

    public Campeonato() {

    }

    public Campeonato(int codigo) {
        setCodigo(codigo);
    }

    public Campeonato(String descricao, int temporada) {
        setDescricao(descricao);
        setTemporada(temporada);
    }

    public Campeonato(int codigo, String descricao, int temporada) {
        setCodigo(codigo);
        setDescricao(descricao);
        setTemporada(temporada);
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getTemporada() {
        return temporada;
    }

    public void setTemporada(int temporada) {
        this.temporada = temporada;
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("Campeonato [codigo=");
        builder.append(codigo);
        builder.append(", descricao=");
        builder.append(descricao);
        builder.append(", temporada=");
        builder.append(temporada);
        builder.append("]");

        return builder.toString();
    }
}
