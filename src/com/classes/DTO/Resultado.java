package com.classes.DTO;

public class Resultado {

    private int codigo;
    private Corrida corrida;
    private Piloto piloto;
    private Veiculo veiculo;
    private int posicao;
    private String situacao;

    public Resultado() {

    }

    public Resultado(int codigo) {
        setCodigo(codigo);
    }

    public Resultado(Corrida corrida, Piloto piloto,
            Veiculo veiculo, int posicao, String situacao) {

        setCorrida(corrida);
        setPiloto(piloto);
        setVeiculo(veiculo);
        setPosicao(posicao);
        setSituacao(situacao);
    }

    public Resultado(int codigo, Corrida corrida,
            Piloto piloto, Veiculo veiculo,
            int posicao, String situacao) {

        setCodigo(codigo);
        setCorrida(corrida);
        setPiloto(piloto);
        setVeiculo(veiculo);
        setPosicao(posicao);
        setSituacao(situacao);
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public Corrida getCorrida() {
        return corrida;
    }

    public void setCorrida(Corrida corrida) {
        this.corrida = corrida;
    }

    public Piloto getPiloto() {
        return piloto;
    }

    public void setPiloto(Piloto piloto) {
        this.piloto = piloto;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }

    public int getPosicao() {
        return posicao;
    }

    public void setPosicao(int posicao) {
        this.posicao = posicao;
    }

    public String getSituacao() {
        return situacao;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        builder.append("Resultado [codigo=");
        builder.append(codigo);
        builder.append(", corrida=");
        builder.append(corrida);
        builder.append(", piloto=");
        builder.append(piloto);
        builder.append(", veiculo=");
        builder.append(veiculo);
        builder.append(", posicao=");
        builder.append(posicao);
        builder.append(", situacao=");
        builder.append(situacao);
        builder.append("]");

        return builder.toString();
    }
}
