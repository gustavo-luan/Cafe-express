/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cafe.express;
import com.mycompany.cafe.express.Produto;
/**
 *
 * @author gusta
 */
public class Produto {
    private String nome;
    private double valorUnitario;
    
    public Produto (String nome, double valorUnitario) {
        if (nome == null || nome.trim().isEmpty()){  
            throw new IllegalArgumentException("Nome Inválido");
        }
        
        if (valorUnitario <=0) {
            throw new IllegalArgumentException("Valor deve ser maior que 0 ");
            }
        
        this.nome = nome;
        this.valorUnitario = valorUnitario; 
            
    }
    
    public double getvalorUnitario (){
        return valorUnitario; 
    }
    
    public String getnome() {
        return nome;
    }
   
}
