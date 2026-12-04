package com.classes.BO;

import java.util.List;

import com.classes.DTO.Resultado;
import com.classes.DTO.Corrida;
import com.classes.DTO.Piloto;
import com.classes.DTO.Veiculo;

import com.classes.DAO.ResultadoDAO;

public class ResultadoBO {

    private boolean validar(Resultado resultado) {

        if (resultado == null) {
            return false;
        }

        if (resultado.getCorrida() == null) {
            return false;
        }

        if (resultado.getPiloto() == null) {
            return false;
        }

        if (resultado.getVeiculo() == null) {
            return false;
        }

        if (resultado.getCorrida().getCodigo() <= 0) {
            return false;
        }

        if (resultado.getPiloto().getCodigo() <= 0) {
            return false;
        }

        if (resultado.getVeiculo().getCodigo() <= 0) {
            return false;
        }

        if (resultado.getSituacao() == null) {
            return false;
        }

        if (resultado.getPosicao() < 0) {
            return false;
        }

        if (resultado.getSituacao().equals("CLASSIFICADO")) {

            return resultado.getPosicao() > 0;
        }

        if (resultado.getSituacao().equals("ABANDONO")) {

            return true;
        }

        if (resultado.getSituacao().equals("DESCLASSIFICADO")) {

            return resultado.getPosicao() == 0;
        }

        if (resultado.getSituacao().equals("NAO_LARGOU")) {

            return resultado.getPosicao() == 0;
        }

        if (resultado.getSituacao().equals("NAO_CLASSIFICADO")) {

            return resultado.getPosicao() == 0;
        }

        return false;
    }

    private boolean validarEquipe(Resultado resultado) {

        PilotoBO pilotoBO = new PilotoBO();

        VeiculoBO veiculoBO = new VeiculoBO();

        Piloto piloto =
                pilotoBO.procurarPorCodigo(resultado.getPiloto());

        Veiculo veiculo =
                veiculoBO.procurarPorCodigo(resultado.getVeiculo());

        if (piloto == null || veiculo == null) {

            return false;
        }

        return piloto.getEquipe().getCodigo()
                == veiculo.getEquipe().getCodigo();
    }

    private boolean validarDuplicidade(Resultado resultado) {

        ResultadoDAO resultadoDAO = new ResultadoDAO();

        List<Resultado> lista =
                resultadoDAO.pesquisarPorCorrida(
                        resultado.getCorrida());

        if (lista == null) {
            return false;
        }

        for (Resultado obj : lista) {

            if (obj.getCodigo() != resultado.getCodigo()) {

                if (obj.getPiloto().getCodigo()
                        == resultado.getPiloto().getCodigo()) {

                    return false;
                }

                if (obj.getVeiculo().getCodigo()
                        == resultado.getVeiculo().getCodigo()) {

                    return false;
                }

                if (resultado.getPosicao() > 0
                        && obj.getPosicao()
                        == resultado.getPosicao()) {

                    return false;
                }
            }
        }

        return true;
    }

    public boolean inserir(Resultado resultado) {

        if (validar(resultado) != true) {
            return false;
        }

        if (resultado.getCodigo() != 0) {
            return false;
        }

        if (validarEquipe(resultado) != true) {
            return false;
        }

        if (existe(resultado)) {
            return false;
        }

        if (validarDuplicidade(resultado) != true) {
            return false;
        }

        ResultadoDAO resultadoDAO = new ResultadoDAO();

        return resultadoDAO.inserir(resultado);
    }

    public boolean alterar(Resultado resultado) {

        if (validar(resultado) != true) {
            return false;
        }

        if (resultado.getCodigo() <= 0) {
            return false;
        }

        ResultadoDAO resultadoDAO = new ResultadoDAO();

        Resultado original =
                resultadoDAO.procurarPorCodigo(resultado);

        if (original == null) {
            return false;
        }

        if (original.getCorrida().getCodigo()
                != resultado.getCorrida().getCodigo()) {

            return false;
        }

        if (original.getPiloto().getCodigo()
                != resultado.getPiloto().getCodigo()) {

            return false;
        }

        if (original.getVeiculo().getCodigo()
                != resultado.getVeiculo().getCodigo()) {

            return false;
        }

        if (validarDuplicidade(resultado) != true) {
            return false;
        }

        return resultadoDAO.alterar(resultado);
    }

    public boolean excluir(Resultado resultado) {

        ResultadoDAO resultadoDAO = new ResultadoDAO();

        return resultadoDAO.excluir(resultado);
    }

    public Resultado procurarPorCodigo(Resultado resultado) {

        ResultadoDAO resultadoDAO = new ResultadoDAO();

        return resultadoDAO.procurarPorCodigo(resultado);
    }

    public Resultado procurarPorCorridaPiloto(
            Resultado resultado) {

        ResultadoDAO resultadoDAO = new ResultadoDAO();

        return resultadoDAO.procurarPorCorridaPiloto(resultado);
    }

    public boolean existe(Resultado resultado) {

        ResultadoDAO resultadoDAO = new ResultadoDAO();

        return resultadoDAO.existe(resultado);
    }

    public List<Resultado> pesquisarTodos() {

        ResultadoDAO resultadoDAO = new ResultadoDAO();

        return resultadoDAO.pesquisarTodos();
    }

    public List<Resultado> pesquisarPorCorrida(Corrida corrida) {

        ResultadoDAO resultadoDAO = new ResultadoDAO();

        return resultadoDAO.pesquisarPorCorrida(corrida);
    }
}
