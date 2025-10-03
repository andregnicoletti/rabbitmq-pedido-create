package com.nicoletti.pedido.model;

import java.util.List;

public record PedidoDTO(
        String descricao,
        long valorTotal,
        List<ItensPedidoDTO> itens
) {
}

