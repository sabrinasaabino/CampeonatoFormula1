package com.classes.BO;

import java.util.List;

import com.classes.DTO.Volta;
import com.classes.DTO.Resultado;

import com.classes.DAO.VoltaDAO;

public class VoltaBO {

    private boolean validar(Volta volta) {

        if (volta == null) {
            return false;
        }

        if (volta.getResultado() == null) {
            return false;
        }

        if (volta.getResultado().getCodigo() <= 0) {
            return false;
        }

        if (volta.getNumero() <= 0) {
            return false;
        }

        if (volta.getTempoMs() <= 0) {
            return false;
        }

        return true;
    }

    public boolean inserir(Volta volta) {

        if (validar(volta) != true) {
            return false;
        }

        if (existe(volta) != true) {

            VoltaDAO voltaDAO = new VoltaDAO();

            return voltaDAO.inserir(volta);
        }

        return false;
    }

    public boolean alterar(Volta volta) {

        if (validar(volta) != true) {
            return false;
        }

        if (volta.getCodigo() <= 0) {
            return false;
        }

        VoltaDAO voltaDAO = new VoltaDAO();

        Volta original =
                voltaDAO.procurarPorCodigo(volta);

        if (original == null) {
            return false;
        }

        if (original.getResultado().getCodigo()
                != volta.getResultado().getCodigo()) {

            return false;
        }

        Volta encontrada =
                voltaDAO.procurarPorResultadoNumero(volta);

        if (encontrada != null) {

            if (encontrada.getCodigo() != volta.getCodigo()) {

                return false;
            }
        }

        return voltaDAO.alterar(volta);
    }

    public boolean excluir(Volta volta) {

        VoltaDAO voltaDAO = new VoltaDAO();

        return voltaDAO.excluir(volta);
    }

    public Volta procurarPorCodigo(Volta volta) {

        VoltaDAO voltaDAO = new VoltaDAO();

        return voltaDAO.procurarPorCodigo(volta);
    }

    public Volta procurarPorResultadoNumero(Volta volta) {

        VoltaDAO voltaDAO = new VoltaDAO();

        return voltaDAO.procurarPorResultadoNumero(volta);
    }

    public boolean existe(Volta volta) {

        VoltaDAO voltaDAO = new VoltaDAO();

        return voltaDAO.existe(volta);
    }

    public List<Volta> pesquisarTodos() {

        VoltaDAO voltaDAO = new VoltaDAO();

        return voltaDAO.pesquisarTodos();
    }

    public List<Volta> pesquisarPorResultado(
            Resultado resultado) {

        VoltaDAO voltaDAO = new VoltaDAO();

        return voltaDAO.pesquisarPorResultado(resultado);
    }
}
