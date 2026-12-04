package com.classes.Main;

import java.util.Scanner;

import com.classes.DTO.Equipe;
import com.classes.BO.EquipeBO;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        EquipeBO equipeBO = new EquipeBO();

        int opcao;

        do {

            System.out.println("\n==============================");
            System.out.println("         F1 MANAGER");
            System.out.println("==============================");
            System.out.println("1 - Listar equipes");
            System.out.println("2 - Listar pilotos");
            System.out.println("3 - Listar veiculos");
            System.out.println("4 - Listar campeonatos");
            System.out.println("5 - Listar circuitos");
            System.out.println("6 - Listar corridas");
            System.out.println("7 - Listar resultados");
            System.out.println("8 - Listar voltas");
            System.out.println("9 - Listar penalidades");
            System.out.println("10 - Gerar relatorios");
            System.out.println("11 - Cadastrar equipe");
            System.out.println("12 - Alterar equipe");
            System.out.println("13 - Excluir equipe");
            System.out.println("0 - Sair");
            System.out.println("==============================");

            System.out.print("Escolha uma opcao: ");
            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {

                case 1:
                    MainPesquisarEquipes.main(args);
                    break;

                case 2:
                    MainPesquisarPilotos.main(args);
                    break;

                case 3:
                    MainPesquisarVeiculos.main(args);
                    break;

                case 4:
                    MainPesquisarCampeonatos.main(args);
                    break;

                case 5:
                    MainPesquisarCircuitos.main(args);
                    break;

                case 6:
                    MainPesquisarCorridas.main(args);
                    break;

                case 7:
                    MainPesquisarResultados.main(args);
                    break;

                case 8:
                    MainPesquisarVoltas.main(args);
                    break;

                case 9:
                    MainPesquisarPenalidades.main(args);
                    break;

                case 10:
                    MainRelatorios.main(args);
                    break;

                case 11:

                    System.out.print("Nome da equipe: ");
                    String descricao = entrada.nextLine();

                    Equipe nova = new Equipe(descricao);

                    if (equipeBO.inserir(nova)) {
                        System.out.println("Equipe cadastrada!");
                    } else {
                        System.out.println("Erro ao cadastrar.");
                    }

                    break;

                case 12:

                    System.out.print("Codigo da equipe: ");
                    int codigo = entrada.nextInt();
                    entrada.nextLine();

                    System.out.print("Novo nome: ");
                    String nome = entrada.nextLine();

                    Equipe equipe = new Equipe(codigo, nome);

                    if (equipeBO.alterar(equipe)) {
                        System.out.println("Equipe alterada!");
                    } else {
                        System.out.println("Erro ao alterar.");
                    }

                    break;

                case 13:

                    System.out.print("Codigo da equipe: ");
                    int codigoExcluir = entrada.nextInt();

                    System.out.print("Confirmar exclusao? 1-Sim / 0-Nao: ");
                    int confirmar = entrada.nextInt();
                    entrada.nextLine();

                    if (confirmar == 1) {

                        Equipe excluir = new Equipe(codigoExcluir);

                        if (equipeBO.excluir(excluir)) {
                            System.out.println("Equipe excluida!");
                        } else {
                            System.out.println("Erro ao excluir.");
                        }

                    } else {
                        System.out.println("Exclusao cancelada.");
                    }

                    break;

                case 0:
                    System.out.println("Sistema encerrado.");
                    break;

                default:
                    System.out.println("Opcao invalida.");
                    break;
            }

        } while (opcao != 0);

        entrada.close();
    }
}