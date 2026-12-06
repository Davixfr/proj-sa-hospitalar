-- =====================================================
-- Sistema Hospitalar - Banco de Dados MySQL (8.0.16+)
-- Entidades: Medico, Paciente, Leito, Internacao
-- =====================================================

DROP DATABASE IF EXISTS db_hospital;
CREATE DATABASE db_hospital
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;
USE db_hospital;

-- -----------------------------------------------------
-- Tabela Medico
-- RN01: CRM unico em todo o sistema
-- -----------------------------------------------------
CREATE TABLE medico (
    id_medico     INT AUTO_INCREMENT PRIMARY KEY,
    nome          VARCHAR(100) NOT NULL,
    crm           VARCHAR(20)  NOT NULL UNIQUE,
    especialidade VARCHAR(80)  NOT NULL
);

-- -----------------------------------------------------
-- Tabela Paciente
-- -----------------------------------------------------
CREATE TABLE paciente (
    id_paciente     INT AUTO_INCREMENT PRIMARY KEY,
    nome            VARCHAR(100) NOT NULL,
    cpf             CHAR(11)     NOT NULL UNIQUE,
    data_nascimento DATE         NOT NULL
);

-- -----------------------------------------------------
-- Tabela Leito
-- ocupado: 0 = Livre (verde) | 1 = Ocupado (vermelho)
-- -----------------------------------------------------
CREATE TABLE leito (
    id_leito      INT AUTO_INCREMENT PRIMARY KEY,
    numero_quarto VARCHAR(10) NOT NULL UNIQUE,
    tipo          VARCHAR(30) NOT NULL,
    ocupado       BOOLEAN     NOT NULL DEFAULT FALSE
);

-- -----------------------------------------------------
-- Tabela Internacao
-- -----------------------------------------------------
CREATE TABLE internacao (
    id_internacao INT AUTO_INCREMENT PRIMARY KEY,
    id_paciente   INT      NOT NULL,
    id_medico     INT      NOT NULL,
    id_leito      INT      NOT NULL,
    data_entrada  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    data_alta     DATETIME NULL,
    FOREIGN KEY (id_paciente) REFERENCES paciente (id_paciente),
    FOREIGN KEY (id_medico)   REFERENCES medico (id_medico),
    FOREIGN KEY (id_leito)    REFERENCES leito (id_leito)
);

-- -----------------------------------------------------
-- DADOS DE EXEMPLO
-- -----------------------------------------------------
INSERT INTO medico (nome, crm, especialidade) VALUES
    ('Dra. Ana Souza',   'CRM/SC 12345', 'Cardiologia'),
    ('Dr. Carlos Lima',  'CRM/SC 23456', 'Ortopedia'),
    ('Dra. Marina Reis', 'CRM/SC 34567', 'Clinica Geral');

INSERT INTO paciente (nome, cpf, data_nascimento) VALUES
    ('Joao Pereira',   '11122233344', '1985-03-12'),
    ('Maria Santos',   '22233344455', '1990-07-25'),
    ('Pedro Oliveira', '33344455566', '1972-11-02');

INSERT INTO leito (numero_quarto, tipo) VALUES
    ('101', 'Enfermaria'),
    ('102', 'Enfermaria'),
    ('201', 'Apartamento'),
    ('301', 'UTI');

-- =====================================================
-- COMANDOS USADOS PELA APLICACAO (Node.js)
-- As regras de negocio sao feitas no codigo, com estes SQLs
-- =====================================================

-- UC02: consultar leitos livres
-- SELECT * FROM leito WHERE ocupado = FALSE;

-- Painel de leitos (verde/vermelho)
-- SELECT * FROM leito;

-- RN02: antes de internar, verificar se o leito esta livre
-- SELECT ocupado FROM leito WHERE id_leito = ?;

-- UC03 / RN03: registrar internacao e ocupar o leito (2 comandos)
-- INSERT INTO internacao (id_paciente, id_medico, id_leito) VALUES (?, ?, ?);
-- UPDATE leito SET ocupado = TRUE WHERE id_leito = ?;

-- RN05: antes da alta, comparar data_alta com data_entrada no codigo
-- SELECT data_entrada, id_leito FROM internacao WHERE id_internacao = ?;

-- UC04 / RN04: registrar alta e liberar o leito (2 comandos)
-- UPDATE internacao SET data_alta = ? WHERE id_internacao = ?;
-- UPDATE leito SET ocupado = FALSE WHERE id_leito = ?;

-- Internacoes ativas com nomes (JOIN)
-- SELECT i.id_internacao, p.nome AS paciente, m.nome AS medico,
--        l.numero_quarto, i.data_entrada
-- FROM internacao i
-- JOIN paciente p ON p.id_paciente = i.id_paciente
-- JOIN medico m   ON m.id_medico = i.id_medico
-- JOIN leito l    ON l.id_leito = i.id_leito
-- WHERE i.data_alta IS NULL;