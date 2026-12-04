package com.classes.DTO;

public class Penalidade {

    private int codigo;
    private Resultado resultado;
    private String descricao;
    private int segundos;

    public Penalidade() {

    }

    public Penalidade(int codigo) {
        setCodigo(codigo);
    }

    public Penalidade(Resultado resultado,
            String descricao, int segundos) {

        setResultado(resultado);
        setDescricao(descricao);
        setSegundos(segundos);
    }

    public Penalidade(int codigo, Resultado resultado,
            String descricao, int segundos) {

        setCodigo(codigo);
        setResultado(resultado);
        setDescricao(descricao);
        setSegundos(segundos);
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public Resultado getResultado() {
        return resultado;
    }

    public void setResultado(Resultado resultado) {
        this.resultado = resultado;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getSegundos() {
        return segundos;
    }

    public void setSegundos(int segundos) {
        this.segundos = segundos;
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("Penalidade [codigo=");
        builder.append(codigo);
        builder.append(", resultado=");
        builder.append(resultado);
        builder.append(", descricao=");
        builder.append(descricao);
        builder.append(", segundos=");
        builder.append(segundos);
        builder.append("]");

        return builder.toString();
    }
}