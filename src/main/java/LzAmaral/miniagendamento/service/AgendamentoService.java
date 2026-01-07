package LzAmaral.miniagendamento.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import LzAmaral.miniagendamento.dto.AgendamentoCreateRequest;
import LzAmaral.miniagendamento.dto.AgendamentoResponse;
import LzAmaral.miniagendamento.mapper.AgendamentoMapper;
import LzAmaral.miniagendamento.repository.AgendamentoRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import LzAmaral.miniagendamento.Model.Agendamento;
import LzAmaral.miniagendamento.Model.StatusAgendamento;

@Service

public class AgendamentoService {

    private final AgendamentoRepository repo;

    public AgendamentoService(AgendamentoRepository repo) {
        this.repo = repo;
    }
    
@Transactional
public AgendamentoResponse criar(@Valid AgendamentoCreateRequest request) {

    validarIntervalo(request.dataInicio(), request.dataFim());
    checkConflito(request.usuario(), request.dataInicio(), request.dataFim(), null);


    Agendamento entity = AgendamentoMapper.toEntity(request);
    entity = repo.save(entity);
    return AgendamentoMapper.toResponse(entity);
    }

    @Transactional
    public AgendamentoResponse atualizar(Long id, @Valid AgendamentoCreateRequest request) {
    Agendamento entity = repo.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Agendamento não encontrado com id: " + id));
    AgendamentoMapper.merge(entity, request);
    validarIntervalo(request.dataInicio(), request.dataFim());
    checkConflito(entity.getUsuario(), request.dataInicio(), request.dataFim(), null);    
    entity = repo.save(entity);
    return AgendamentoMapper.toResponse(entity);
    }


    @Transactional
    public AgendamentoResponse cancelar(long id) {
        Agendamento entity = repo.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Agendamento não encontrado com id"));
            entity.setStatus(StatusAgendamento.CANCELADO);
            entity = repo.save(entity);
            return AgendamentoMapper.toResponse(entity);
        }

    @Transactional
    public AgendamentoResponse concluir(long id) {
        Agendamento entity = repo.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Agendamento não encontrado com id"));
            entity.setStatus(StatusAgendamento.CONCLUIDO);
            entity = repo.save(entity);
            return AgendamentoMapper.toResponse(entity);
        }

    public AgendamentoResponse buscarPorId(Long id) {
        Agendamento entity = repo.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Agendamento não encontrado com id: " + id));
        return AgendamentoMapper.toResponse(entity);
    }


    private void validarIntervalo( LocalDateTime dataInicio, LocalDateTime dataFim) {
        if (dataInicio == null || dataFim == null || dataInicio.isBefore(dataFim)) {
            throw new IllegalArgumentException("Data de início deve ser anterior à data de fim.");
        }
    } 

    private void checkConflito(String usuario, LocalDateTime dataInicio, LocalDateTime dataFim, Long ignoreId) {
        boolean existsConflito = repo.existsConfflito(usuario, dataInicio, dataFim, ignoreId);
        if (existsConflito) {
            throw new IllegalArgumentException("Conflito de agendamento para o usuário no horario especificado.");
        }
    }
}
