package br.com.etechoracio.playlivros.model;

import br.com.etechoracio.playlivros.interfeice.Publicacao;

public class SacolaDeCompras {
    private double total;

    public void adicionar(Publicacao livro){
        total += livro.getpreco();
    }

    public void exibirTotal(){
        System.out.println("-------------------------");
        System.out.println("Total: " + total);
    }
}
