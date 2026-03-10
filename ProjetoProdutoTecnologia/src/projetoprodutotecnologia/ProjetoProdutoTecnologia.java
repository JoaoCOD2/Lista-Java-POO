/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package projetoprodutotecnologia;

/**
 *
 * @author joaop
 */
public class ProjetoProdutoTecnologia {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        // Criando dois objetos
        ProdutoTecnologia produto1 = new ProdutoTecnologia("Notebook", "Dell", 4500.00, 10);
        ProdutoTecnologia produto2 = new ProdutoTecnologia("Mouse Gamer", "Logitech", 250.00, 25);

        // Exibindo os dados
        produto1.exibirProduto();
        produto2.exibirProduto();
    }
}
