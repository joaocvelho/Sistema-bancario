-- =============================================================
-- SCRIPT DE CRIAÇÃO DO BANCO DE DADOS - SISTEMA BANCÁRIO
-- =============================================================
-- Execute no SQL Server Management Studio (SSMS) ou sqlcmd

-- Criação do banco (se não existir)
IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = 'banco_db')
BEGIN
    CREATE DATABASE banco_db;
END
GO

USE banco_db;
GO

-- Tabela de Clientes
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'clientes')
BEGIN
    CREATE TABLE clientes (
        id BIGINT IDENTITY(1,1) PRIMARY KEY,
        nome VARCHAR(150) NOT NULL,
        cpf VARCHAR(11) NOT NULL UNIQUE,
        email VARCHAR(100) NULL,
        telefone VARCHAR(20) NULL,
        data_cadastro DATE NOT NULL DEFAULT GETDATE(),
        endereco VARCHAR(255) NULL
    );
END
GO

-- Tabela de Contas
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'contas')
BEGIN
    CREATE TABLE contas (
        id BIGINT IDENTITY(1,1) PRIMARY KEY,
        numero VARCHAR(10) NOT NULL UNIQUE,
        agencia VARCHAR(6) NOT NULL,
        saldo DECIMAL(18,2) NOT NULL DEFAULT 0.00,
        tipo_conta VARCHAR(10) NOT NULL CHECK (tipo_conta IN ('CORRENTE', 'POUPANCA', 'SALARIO')),
        data_abertura DATE NOT NULL DEFAULT GETDATE(),
        ativa BIT NOT NULL DEFAULT 1,
        cliente_id BIGINT NOT NULL,
        CONSTRAINT FK_contas_clientes FOREIGN KEY (cliente_id) REFERENCES clientes(id)
    );
END
GO

-- Tabela de Transações
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'transacoes')
BEGIN
    CREATE TABLE transacoes (
        id BIGINT IDENTITY(1,1) PRIMARY KEY,
        tipo VARCHAR(15) NOT NULL CHECK (tipo IN ('SAQUE', 'DEPOSITO', 'TRANSFERENCIA', 'PIX')),
        valor DECIMAL(18,2) NOT NULL CHECK (valor > 0),
        data_hora DATETIME2 NOT NULL DEFAULT GETDATE(),
        descricao VARCHAR(255) NULL,
        conta_origem_id BIGINT NOT NULL,
        conta_destino_id BIGINT NULL,
        CONSTRAINT FK_transacoes_conta_origem FOREIGN KEY (conta_origem_id) REFERENCES contas(id),
        CONSTRAINT FK_transacoes_conta_destino FOREIGN KEY (conta_destino_id) REFERENCES contas(id)
    );
END
GO

-- Tabela de Chaves Pix
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'chaves_pix')
BEGIN
    CREATE TABLE chaves_pix (
        id BIGINT IDENTITY(1,1) PRIMARY KEY,
        tipo_chave VARCHAR(10) NOT NULL CHECK (tipo_chave IN ('CPF', 'EMAIL', 'TELEFONE', 'ALEATORIA')),
        chave VARCHAR(100) NOT NULL UNIQUE,
        data_cadastro DATETIME2 NOT NULL DEFAULT GETDATE(),
        ativa BIT NOT NULL DEFAULT 1,
        conta_id BIGINT NOT NULL,
        CONSTRAINT FK_chaves_pix_conta FOREIGN KEY (conta_id) REFERENCES contas(id)
    );
END
GO

-- Índices para melhor performance
CREATE INDEX IF NOT EXISTS idx_contas_cliente ON contas(cliente_id);
CREATE INDEX IF NOT EXISTS idx_transacoes_origem ON transacoes(conta_origem_id);
CREATE INDEX IF NOT EXISTS idx_transacoes_destino ON transacoes(conta_destino_id);
CREATE INDEX IF NOT EXISTS idx_chaves_pix_conta ON chaves_pix(conta_id);
GO

PRINT 'Banco de dados configurado com sucesso!';
GO
