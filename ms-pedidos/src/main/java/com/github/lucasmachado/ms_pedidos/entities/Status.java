package com.github.lucasmachado.ms_pedidos.entities;

public enum Status {
    CRIADO,
    PAGAMENTO_PENDENTE,
    PAGO,
    CONFIRMADO,
    FALHA_PAGAMENTO,
    SAIU_PARARA_ENTREGA,
    ENTREGUE,
    CANCELADO
}
