package com.classes.DTO;

public class Corrida {

    private int codigo;
    private int etapa;
    private String dataCorrida;
    private Campeonato campeonato;
    private Circuito circuito;

    public Corrida() {

    }

    public Corrida(int codigo) {
        setCodigo(codigo);
    }

    public Corrida(int etapa, String dataCorrida,
            Campeonato campeonato, Circuito circuito) {

        setEtapa(etapa);
        setDataCorrida(dataCorrida);
        setCampeonato(campeonato);
        setCircuito(circuito);
    }

    public Corrida(int codigo, int etapa, String dataCorrida,
            Campeonato campeonato, Circuito circuito) {

        setCodigo(codigo);
        setEtapa(etapa);
        setDataCorrida(dataCorrida);
        setCampeonato(campeonato);
        setCircuito(circuito);
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getEtapa() {
        return etapa;
    }

    public void setEtapa(int etapa) {
        this.etapa = etapa;
    }

    public String getDataCorrida() {
        return dataCorrida;
    }

    public void setDataCorrida(String dataCorrida) {
        this.dataCorrida = dataCorrida;
    }

    public Campeonato getCampeonato() {
        return campeonato;
    }

    public void setCampeonato(Campeonato campeonato) {
        this.campeonato = campeonato;
    }

    public Circuito getCircuito() {
        return circuito;
    }

    public void setCircuito(Circuito circuito) {
        this.circuito = circuito;
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("Corrida [codigo=");
        builder.append(codigo);
        builder.append(", etapa=");
        builder.append(etapa);
        builder.append(", dataCorrida=");
        builder.append(dataCorrida);
        builder.append(", campeonato=");
        builder.append(campeonato);
        builder.append(", circuito=");
        builder.append(circuito);
        builder.append("]");

        return builder.toString();
    }
}
