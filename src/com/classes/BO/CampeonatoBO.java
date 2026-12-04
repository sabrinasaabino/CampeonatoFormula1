package com.classes.BO;

import java.util.List;

import com.classes.DTO.Campeonato;
import com.classes.DAO.CampeonatoDAO;

public class CampeonatoBO {

    private boolean validar(Campeonato campeonato) {

        if (campeonato == null) {
            return false;
        }

        if (campeonato.getDescricao() == null) {
            return false;
        }

        if (campeonato.getDescricao().equals("")) {
            return false;
        }

        if (campeonato.getTemporada() <= 0) {
            return false;
        }

        return true;
    }

    public boolean inserir(Campeonato campeonato) {

        if (validar(campeonato) != true) {
            return false;
        }

        if (existe(campeonato) != true) {

            CampeonatoDAO campeonatoDAO = new CampeonatoDAO();

            return campeonatoDAO.inserir(campeonato);
        }

        return false;
    }

    public boolean alterar(Campeonato campeonato) {

        if (validar(campeonato) != true) {
            return false;
        }

        if (campeonato.getCodigo() <= 0) {
            return false;
        }

        CampeonatoDAO campeonatoDAO = new CampeonatoDAO();

        Campeonato original =
                campeonatoDAO.procurarPorCodigo(campeonato);

        if (original == null) {
            return false;
        }

        Campeonato encontrado =
                campeonatoDAO.procurarPorDescricaoTemporada(
                        campeonato);

        if (encontrado != null) {

            if (encontrado.getCodigo() != campeonato.getCodigo()) {

                return false;
            }
        }

        return campeonatoDAO.alterar(campeonato);
    }

    public boolean excluir(Campeonato campeonato) {

        CampeonatoDAO campeonatoDAO = new CampeonatoDAO();

        return campeonatoDAO.excluir(campeonato);
    }

    public Campeonato procurarPorCodigo(Campeonato campeonato) {

        CampeonatoDAO campeonatoDAO = new CampeonatoDAO();

        return campeonatoDAO.procurarPorCodigo(campeonato);
    }

    public Campeonato procurarPorDescricaoTemporada(
            Campeonato campeonato) {

        CampeonatoDAO campeonatoDAO = new CampeonatoDAO();

        return campeonatoDAO.procurarPorDescricaoTemporada(
                campeonato);
    }

    public boolean existe(Campeonato campeonato) {

        CampeonatoDAO campeonatoDAO = new CampeonatoDAO();

        return campeonatoDAO.existe(campeonato);
    }

    public List<Campeonato> pesquisarTodos() {

        CampeonatoDAO campeonatoDAO = new CampeonatoDAO();

        return campeonatoDAO.pesquisarTodos();
    }
}
