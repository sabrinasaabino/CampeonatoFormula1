package com.classes.DTO;

public class Volta {

    private int codigo;
    private Resultado resultado;
    private int numero;
    private int tempoMs;

    public Volta() {

    }

    public Volta(int codigo) {
        setCodigo(codigo);
    }

    public Volta(Resultado resultado, int numero, int tempoMs) {

        setResultado(resultado);
        setNumero(numero);
        setTempoMs(tempoMs);
    }

    public Volta(int codigo, Resultado resultado,
            int numero, int tempoMs) {

        setCodigo(codigo);
        setResultado(resultado);
        setNumero(numero);
        setTempoMs(tempoMs);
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

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getTempoMs() {
        return tempoMs;
    }

    public void setTempoMs(int tempoMs) {
        this.tempoMs = tempoMs;
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("Volta [codigo=");
        builder.append(codigo);
        builder.append(", resultado=");
        builder.append(resultado);
        builder.append(", numero=");
        builder.append(numero);
        builder.append(", tempoMs=");
        builder.append(tempoMs);
        builder.append("]");

        return builder.toString();
    }
}
