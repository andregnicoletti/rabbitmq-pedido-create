package com.nicoletti.pedido.service;

import com.nicoletti.pedido.model.ItemPedido;
import com.nicoletti.pedido.model.Pedido;
import com.nicoletti.pedido.model.PedidoDTO;
import com.nicoletti.pedido.repository.PedidoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@Transactional(propagation = Propagation.NEVER)
public class PedidoService {

    private PedidoRepository pedidoRepository;
    private RabbitService  rabbitService;

    public PedidoService(PedidoRepository pedidoRepository, RabbitService rabbitService) {
        this.pedidoRepository = pedidoRepository;
        this.rabbitService = rabbitService;
    }

    public void novoPedido(PedidoDTO dto) {

        Pedido pedido = new Pedido();
        pedido.setDescricao(dto.descricao());
        pedido.setValorTotal(dto.valorTotal());

        if (!Objects.isNull(dto.itens())) {
            dto.itens().forEach(item -> {
                ItemPedido itemPedido = new ItemPedido();
                itemPedido.setNome(item.nome());
                itemPedido.setQuantidade(item.quantidade());
                itemPedido.setPreco(item.preco());
                pedido.addItem(itemPedido);
            });
        }
        pedidoRepository.save(pedido);
        rabbitService.convertAndSend("teste");

    }

    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }


}
