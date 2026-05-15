/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testes;

/**
 *
 * @author gusta
 */
import org.junit.jupiter.api.Test; 
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import com.mycompany.cafe.express.Produto;
import com.mycompany.cafe.express.ItemPedido;

public class ItemPedidoTeste {

    @Test
    public void deveCriarItemPedido() {

        Produto produto = new Produto("Café", 5.0);
        ItemPedido item = new ItemPedido(produto, 2);   
        assertNotNull(item);
    }
    @Test
    void naoDevePermitirProdutoNulo() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ItemPedido(null, 1);
        });
    }  
}
