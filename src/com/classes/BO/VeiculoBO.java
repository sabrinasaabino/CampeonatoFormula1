package com.classes.BO;

import java.util.List;

import com.classes.DTO.Veiculo;
import com.classes.DAO.VeiculoDAO;

public class VeiculoBO {

    private boolean validar(Veiculo veiculo) {

        if (veiculo == null) {
            return false;
        }

        if (veiculo.getIdentificacao() == null) {
            return false;
        }

        if (veiculo.getIdentificacao().equals("")) {
            return false;
        }

        if (veiculo.getEquipe() == null) {
            return false;
        }

        if (veiculo.getEquipe().getCodigo() <= 0) {
            return false;
        }

        return true;
    }

    public boolean inserir(Veiculo veiculo) {

        if (validar(veiculo) != true) {
            return false;
        }

        if (existe(veiculo) != true) {

            VeiculoDAO veiculoDAO = new VeiculoDAO();

            return veiculoDAO.inserir(veiculo);
        }

        return false;
    }

    public boolean alterar(Veiculo veiculo) {

        if (validar(veiculo) != true) {
            return false;
        }

        if (veiculo.getCodigo() <= 0) {
            return false;
        }

        VeiculoDAO veiculoDAO = new VeiculoDAO();

        Veiculo original =
                veiculoDAO.procurarPorCodigo(veiculo);

        if (original == null) {
            return false;
        }

        if (original.getEquipe().getCodigo()
                != veiculo.getEquipe().getCodigo()) {

            return false;
        }

        Veiculo encontrado =
                veiculoDAO.procurarPorIdentificacao(veiculo);

        if (encontrado != null) {

            if (encontrado.getCodigo() != veiculo.getCodigo()) {

                return false;
            }
        }

        return veiculoDAO.alterar(veiculo);
    }

    public boolean excluir(Veiculo veiculo) {

        VeiculoDAO veiculoDAO = new VeiculoDAO();

        return veiculoDAO.excluir(veiculo);
    }

    public Veiculo procurarPorCodigo(Veiculo veiculo) {

        VeiculoDAO veiculoDAO = new VeiculoDAO();

        return veiculoDAO.procurarPorCodigo(veiculo);
    }

    public Veiculo procurarPorIdentificacao(Veiculo veiculo) {

        VeiculoDAO veiculoDAO = new VeiculoDAO();

        return veiculoDAO.procurarPorIdentificacao(veiculo);
    }

    public boolean existe(Veiculo veiculo) {

        VeiculoDAO veiculoDAO = new VeiculoDAO();

        return veiculoDAO.existe(veiculo);
    }

    public List<Veiculo> pesquisarTodos() {

        VeiculoDAO veiculoDAO = new VeiculoDAO();

        return veiculoDAO.pesquisarTodos();
    }
}
