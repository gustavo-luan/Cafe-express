/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cafe.express;

/**
 *
 * @author gusta
 */
public class ItemPedido {
    private Produto produto;
    private int quantidade;
    
    public ItemPedido (Produto produto, int quanitdade) {
        if (produto == null) {
            throw new IllegalArgumentException("Produto não pode ser nulo");
        }    
        if (quantidade <= 0 ) {
            throw new IllegalArgumentException("Quantidade tem que ser maior que 0");
        }
        this.produto = produto;
        this.quantidade = quantidade;      
   }
    
   /**
    * Calcula o valor total deste item (preço * quantidade).
    * @return o subtotal calculado.
    */
    public double CalcularSubTotal () {
        return produto.getvalorUnitario() * quantidade;
      
    }
    
    public Produto getproduto() {
        return produto;
    }
    
    public int getquantiade() {
        return quantidade;
    }
    
}
