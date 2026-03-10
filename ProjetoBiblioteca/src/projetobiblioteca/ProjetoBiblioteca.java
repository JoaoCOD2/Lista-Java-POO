/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package projetobiblioteca;

/**
 *
 * @author joaop
 */
public class ProjetoBiblioteca {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        // 1. Criar um livro
        LivroBiblioteca livro = new LivroBiblioteca(
                "Dom Casmurro",
                "Machado de Assis",
                256,
                1899
        );

        // 2. Alterar o ano usando setter
        livro.setAnoPublicacao(1900);

        // 3. Mostrar os dados usando getters
        System.out.println("Título: " + livro.getTitulo());
        System.out.println("Autor: " + livro.getAutor());
        System.out.println("Número de páginas: " + livro.getNumeroPaginas());
        System.out.println("Ano de publicação: " + livro.getAnoPublicacao());
    }
}
