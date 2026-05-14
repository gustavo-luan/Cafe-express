/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cafe.express;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author gusta
 */
public class Pedido {

    private List<ItemPedido> itens = new ArrayList<>();
    private StatusPedido status;

    public Pedido() {
        this.status = StatusPedido.PENDENTE;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public List<ItemPedido> getItens() {
        return itens;
    }

    public void adicionarItem(ItemPedido item) {

        if (item == null) {
            throw new IllegalArgumentException("Item não pode ser nulo");
        }

        itens.add(item);
    }

    public double calcularTotal() {

        double total = 0;

        for (ItemPedido item : itens) {
            total += item.CalcularSubTotal();
        }

        return total;
    }

    public void pagar() {

        if (status != StatusPedido.PENDENTE) {
            throw new IllegalStateException("Somente pedidos pendentes podem ser pagos");
        }

        status = StatusPedido.PAGO;
    }

    public void iniciarPreparo() {

        if (status != StatusPedido.PAGO) {
            throw new IllegalStateException("Somente pedidos pagos podem ir para preparo");
        }

        status = StatusPedido.EM_PREPARO;
    }


    public void finalizar() {

        if (status != StatusPedido.EM_PREPARO) {
            throw new IllegalStateException("Somente pedidos em preparo podem ser finalizados");
        }

        status = StatusPedido.FINALIZADO;
    }
}

