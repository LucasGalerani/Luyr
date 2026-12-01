package com.luyr.Luyr.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

@AllArgsConstructor
@Getter
public enum OrderStatus {
    PENDENTE("Pendente"),
    PAGAMENTO_APROVADO("Pagamento aprovado"),
    EM_SEPARACAO("Em separação"),
    PRONTO_PARA_ENVIO("Pronto para envio"),
    ENVIADO("Enviado"),
    ENTREGUE("Entregue"),
    AGUARDANDO_RETIRADA("Aguardando retirada"),
    RETIRADO("Retirado"),
    CANCELADO("Cancelado"),
    DEVOLVIDO("Devolvido"),
    TROCA_SOLICITADA("Troca solicitada"),
    TROCA_EM_PROCESSO("Troca em processo"),
    TROCADO("Trocado"),
    REEMBOLSADO("Reembolsado"),
    FALHA_ENTREGA("Falha na entrega");

    private final String label;

    public static boolean contains(String value) {
        return Arrays.stream(values())
                .anyMatch(c -> c.name().equalsIgnoreCase(value));
    }
}
