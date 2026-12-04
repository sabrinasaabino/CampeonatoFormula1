package com.classes.BO;

import java.util.List;

import com.classes.DTO.Penalidade;
import com.classes.DTO.Resultado;

import com.classes.DAO.PenalidadeDAO;

public class PenalidadeBO {

    private boolean validar(Penalidade penalidade) {

        if (penalidade == null) {
            return false;
        }

        if (penalidade.getResultado() == null) {
            return false;
        }

        if (penalidade.getResultado().getCodigo() <= 0) {
            return false;
        }

        if (penalidade.getDescricao() == null) {
            return false;
        }

        if (penalidade.getDescricao().equals("")) {
            return false;
        }

        if (penalidade.getSegundos() < 0) {
            return false;
        }

        return true;
    }

    public boolean inserir(Penalidade penalidade) {

        if (validar(penalidade) != true) {
            return false;
        }

        if (penalidade.getCodigo() != 0) {
            return false;
        }

        PenalidadeDAO penalidadeDAO = new PenalidadeDAO();

        return penalidadeDAO.inserir(penalidade);
    }

    public boolean alterar(Penalidade penalidade) {

        if (validar(penalidade) != true) {
            return false;
        }

        if (penalidade.getCodigo() <= 0) {
            return false;
        }

        PenalidadeDAO penalidadeDAO = new PenalidadeDAO();

        Penalidade original =
                penalidadeDAO.procurarPorCodigo(penalidade);

        if (original == null) {
            return false;
        }

        if (original.getResultado().getCodigo()
                != penalidade.getResultado().getCodigo()) {

            return false;
        }

        return penalidadeDAO.alterar(penalidade);
    }

    public boolean excluir(Penalidade penalidade) {

        PenalidadeDAO penalidadeDAO = new PenalidadeDAO();

        return penalidadeDAO.excluir(penalidade);
    }

    public Penalidade procurarPorCodigo(
            Penalidade penalidade) {

        PenalidadeDAO penalidadeDAO = new PenalidadeDAO();

        return penalidadeDAO.procurarPorCodigo(penalidade);
    }

    public boolean existe(Penalidade penalidade) {

        PenalidadeDAO penalidadeDAO = new PenalidadeDAO();

        return penalidadeDAO.existe(penalidade);
    }

    public List<Penalidade> pesquisarTodos() {

        PenalidadeDAO penalidadeDAO = new PenalidadeDAO();

        return penalidadeDAO.pesquisarTodos();
    }

    public List<Penalidade> pesquisarPorResultado(
            Resultado resultado) {

        PenalidadeDAO penalidadeDAO = new PenalidadeDAO();

        return penalidadeDAO.pesquisarPorResultado(resultado);
    }
}
