package com.nicoletti.pedido.model;

public record ItensPedidoDTO(
        Long id,
        String nome,
        int quantidade,
        long preco
) {
}
