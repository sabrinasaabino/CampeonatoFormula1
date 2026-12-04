package com.classes.Main;

import com.classes.DTO.Equipe;

public class MainTesteEquipe {

	public static void main(String[] args) {
		
		Equipe equipe1 = new Equipe(1, "Ferrari");
		
		Equipe equipe2 = new Equipe(2, "McLaren");
		
		Equipe equipe3 = new Equipe();
		
		equipe3.setCodigo(3);
		equipe3.setDescricao("Mercedes");
		
        System.out.println(" --CADASTRO DE EQUIPES-- ");
        System.out.println("  ");

        System.out.println(equipe1.toString());
        System.out.println(equipe2.toString());
        System.out.println(equipe3.toString());

	}

}
