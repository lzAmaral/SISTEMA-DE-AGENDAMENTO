package LzAmaral.miniagendamento.dto;

import java.time.LocalDateTime;

import LzAmaral.miniagendamento.Model.StatusAgendamento;

public record AgendamentoResponse   (

    Long id,
    String titulo,
    String descricao,
    String dataInicio,
    String dataFim,
    StatusAgendamento status,
    String usuario,
    LocalDateTime criadoEm,
    LocalDateTime atualizadoEm) {
}
