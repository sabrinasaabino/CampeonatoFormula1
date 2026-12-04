package com.classes.DTO;

public class Piloto {

    private int codigo;
    private String nome;
    private int numero;
    private Equipe equipe;

    public Piloto() {

    }

    public Piloto(int codigo) {
        setCodigo(codigo);
    }

    public Piloto(String nome, int numero, Equipe equipe) {
        setNome(nome);
        setNumero(numero);
        setEquipe(equipe);
    }

    public Piloto(int codigo, String nome, int numero, Equipe equipe) {
        setCodigo(codigo);
        setNome(nome);
        setNumero(numero);
        setEquipe(equipe);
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

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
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

        builder.append("Piloto [codigo=");
        builder.append(codigo);
        builder.append(", nome=");
        builder.append(nome);
        builder.append(", numero=");
        builder.append(numero);
        builder.append(", equipe=");
        builder.append(equipe);
        builder.append("]");

        return builder.toString();
    }
}