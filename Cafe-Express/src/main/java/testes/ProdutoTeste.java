/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testes;
import com.mycompany.cafe.express.Produto;
/**
 *
 * @author gusta
 */

import org.junit.jupiter.api.Test; 
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ProdutoTeste {
    @Test
    void naoDevePermitirNomeVazio() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Produto("", 10.0);
        });
    }

    @Test
    void naoDevePermitirPrecoNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Produto("Café", -5.0);
        });
    }
}
