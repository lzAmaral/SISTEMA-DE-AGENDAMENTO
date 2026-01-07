package LzAmaral.miniagendamento.mapper;

import java.time.LocalDateTime;

import LzAmaral.miniagendamento.Model.Agendamento;
import LzAmaral.miniagendamento.Model.StatusAgendamento;
import LzAmaral.miniagendamento.dto.AgendamentoCreateRequest;
import LzAmaral.miniagendamento.dto.AgendamentoResponse;


public class AgendamentoMapper {
    public static Agendamento toEntity(AgendamentoCreateRequest request) {
        return Agendamento.builder()
            .titulo(request.titulo())
            .descricao(request.descricao())
            .dataInicio(request.dataInicio())
            .dataFim(request.dataFim())
            .usuario(request.usuario())
            .status(StatusAgendamento.AGENDADO)
            .criadoEm(LocalDateTime.now())
            .atualizadoEm(LocalDateTime.now())
            .build();
    }

    public static void merge(Agendamento entity, AgendamentoCreateRequest request) {
       if (request.titulo() != null) {
            entity.setTitulo(request.titulo());
        }
        if (request.descricao() != null) {
            entity.setDescricao(request.descricao());
        }
        if (request.dataInicio() != null) {
            entity.setDataInicio(request.dataInicio());
        }
        if (request.dataFim() != null) {
            entity.setDataFim(request.dataFim());
        }
    }

    public static AgendamentoResponse toResponse(Agendamento a) {
        return new AgendamentoResponse(
            a.getId(),
            a.getTitulo(),
            a.getDescricao(),
            a.getDataInicio(),
            a.getDataFim(),
            a.getStatus(),
            a.getUsuario(),
            a.getCriadoEm(),
            a.getAtualizadoEm() );
    }
}
