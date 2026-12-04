package com.classes.DTO;

public class Circuito {

    private int codigo;
    private String nome;
    private String pais;

    public Circuito() {

    }

    public Circuito(int codigo) {
        setCodigo(codigo);
    }

    public Circuito(String nome, String pais) {
        setNome(nome);
        setPais(pais);
    }

    public Circuito(int codigo, String nome, String pais) {
        setCodigo(codigo);
        setNome(nome);
        setPais(pais);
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

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("Circuito [codigo=");
        builder.append(codigo);
        builder.append(", nome=");
        builder.append(nome);
        builder.append(", pais=");
        builder.append(pais);
        builder.append("]");

        return builder.toString();
    }
}
