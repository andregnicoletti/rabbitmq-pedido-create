package com.nicoletti.pedido.controller;

import com.nicoletti.pedido.model.Pedido;
import com.nicoletti.pedido.model.PedidoDTO;
import com.nicoletti.pedido.service.PedidoService;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    public ResponseEntity<Void> criarPedido(@RequestBody PedidoDTO pedidoDto) {
        System.out.println("chegou dto na requisição: " + pedidoDto);
        pedidoService.novoPedido(pedidoDto);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public List<Pedido> listarPedidos() {
        return pedidoService.listarPedidos();
    }

}
