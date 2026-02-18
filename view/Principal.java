package view;

import controller.RecursividadeController;

public class Principal{
    public static void main(String[] args){
        RecursividadeController rc = new RecursividadeController();

        int[] vetor = {-10,-4,3,1,6,-8};
        int totalNegativos = rc.ExibirNegativos(vetor, 0);
        System.out.println("Total de negativos: "+totalNegativos);
    }
}