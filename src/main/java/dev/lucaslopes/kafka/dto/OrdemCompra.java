package dev.lucaslopes.kafka.dto;

public record OrdemCompra(Long id, String produto, int quantidade, Double preco) {
}
