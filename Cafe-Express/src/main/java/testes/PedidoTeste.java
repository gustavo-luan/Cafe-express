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
import com.mycompany.cafe.express.Pedido;
import static org.junit.jupiter.api.Assertions.assertEquals;
import com.mycompany.cafe.express.StatusPedido;

public class PedidoTeste {
    
      @Test
    void pedidoDeveIniciarComoPendente() {
        
        Pedido pedido = new Pedido();
        assertEquals(StatusPedido.PENDENTE, pedido.getStatus());
    }
    
     @Test
    void deveAlterarStatusParaEmPreparo() {

        Pedido pedido = new Pedido();
        
        pedido.pagar();
        pedido.iniciarPreparo();
        
        assertEquals(StatusPedido.EM_PREPARO, pedido.getStatus());
        
    }
    
    @Test
    void deveFinalizarPedido() {

        Pedido pedido = new Pedido();

        pedido.pagar();
        pedido.iniciarPreparo();
        pedido.finalizar();

        assertEquals(StatusPedido.FINALIZADO, pedido.getStatus());
    }
}
