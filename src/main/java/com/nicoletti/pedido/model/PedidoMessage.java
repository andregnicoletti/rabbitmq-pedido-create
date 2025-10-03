package com.nicoletti.pedido.model;

public record PedidoMessage(
        String id,
        String descricao,
        long valorCentavos
) {
}

