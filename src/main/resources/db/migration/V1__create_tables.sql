-- Active: 1765678227471@@127.0.0.1@5432@miniagendamento
CREATE TABLE tb_agendamentos (
    id SERIAL PRIMARY KEY,
    titulo VARCHAR(120) NOT NULL,
    descricao TEXT,
    data_inicio TIMESTAMP NOT NULL,
    data_fim TIMESTAMP NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'AGENDADO',
    usuario VARCHAR(80) NOT NULL,
    criado_em TIMESTAMP NOT NULL DEFAULT NOW(),
    atualizado_em TIMESTAMP NOT NULL DEFAULT NOW(),
    CONSTRAINT ck_status CHECK (status IN ('AGENDADO', 'CANCELADO', 'CONCLUIDO')),
    CONSTRAINT ck_intervalo CHECK (data_inicio < data_fim)
);

CREATE INDEX idx_ag_usuario_inicio_fim
ON tb_agendamentos (usuario, data_inicio, data_fim);


CREATE OR REPLACE FUNCTION set_atualizado_em()
RETURNS TRIGGER AS $$
BEGIN
    NEW.atualizado_em := NOW();
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_set_atualizado_em
BEFORE UPDATE ON tb_agendamentos
FOR EACH ROW
EXECUTE FUNCTION set_atualizado_em();
