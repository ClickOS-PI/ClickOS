-- ==========================================
-- SCRIPT OFICIAL DO BANCO DE DADOS - CLICKOS
-- SGBD: PostgreSQL | Banco: clickos
-- ==========================================

-- 1. Tabela de Funcionários (Login e Recuperação de Senha)
CREATE TABLE Funcionario (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    login VARCHAR(50) NOT NULL UNIQUE,
    senha VARCHAR(100) NOT NULL,
    primeiroAcesso BOOLEAN NOT NULL DEFAULT TRUE
);

-- 2. Tabela de Clientes (PF e PJ)
CREATE TABLE Cliente (
    codigoDoCliente SERIAL PRIMARY KEY,
    tipoCliente CHAR(2) NOT NULL CHECK (tipoCliente IN ('PF', 'PJ')),
    cpf_cnpj VARCHAR(14) NOT NULL UNIQUE,
    nome_RazaoSocial VARCHAR(100) NOT NULL,
    nomeSocial VARCHAR(100),
    telefone_ddd VARCHAR(2) NOT NULL,
    telefone_numero VARCHAR(9) NOT NULL
);

-- 3. Tabela de Equipamentos
CREATE TABLE Equipamento (
    codigoDoEquipamento SERIAL PRIMARY KEY,
    tipo VARCHAR(50) NOT NULL,
    marca VARCHAR(50) NOT NULL,
    modelo VARCHAR(50) NOT NULL,
    numeroDeSerie VARCHAR(100) UNIQUE
);

-- 4. Tabela de Técnicos
CREATE TABLE Tecnico (
    codigoDoTecnico SERIAL PRIMARY KEY,
    nomeCompleto VARCHAR(100) NOT NULL,
    cargo VARCHAR(50) NOT NULL
);

-- 5. Tabela de Peças
CREATE TABLE Pecas (
    codigoDaPeca SERIAL PRIMARY KEY,
    nomeDaPeca VARCHAR(100) NOT NULL,
    descricaoDaPeca TEXT,
    valorUnitario NUMERIC(10, 2) NOT NULL CHECK (valorUnitario >= 0)
);

-- 6. Tabela de Serviços
CREATE TABLE Servicos (
    codigoDoServico SERIAL PRIMARY KEY,
    descricaoDoServico VARCHAR(100) NOT NULL,
    valorServico NUMERIC(10, 2) NOT NULL CHECK (valorServico >= 0)
);

-- 7. Tabela de Ordens de Serviço
CREATE TABLE OrdemServico (
    numeroOS SERIAL PRIMARY KEY,
    dataDeAbertura DATE NOT NULL DEFAULT CURRENT_DATE,
    dataDePrevisao DATE,
    avariasNaEntrada TEXT,
    itensRecebidos TEXT,
    status VARCHAR(20) NOT NULL DEFAULT 'Orçamento'
        CHECK (status IN ('Orçamento', 'Aberta', 'Em andamento', 'Concluída')),
    descricaoDoProblema TEXT NOT NULL,
    valorEstimado NUMERIC(10, 2) NOT NULL DEFAULT 0.00 CHECK (valorEstimado >= 0),
    termoDeRiscoAceito BOOLEAN NOT NULL DEFAULT FALSE,
    dataDeConclusao DATE,
    codigoDoCliente INT NOT NULL REFERENCES Cliente(codigoDoCliente),
    codigoDoEquipamento INT NOT NULL REFERENCES Equipamento(codigoDoEquipamento)
);

-- 8. Tabela Associativa: Peças utilizadas na OS
CREATE TABLE PecasOS (
    numeroOS INT NOT NULL REFERENCES OrdemServico(numeroOS) ON DELETE CASCADE,
    codigoDaPeca INT NOT NULL REFERENCES Pecas(codigoDaPeca),
    quantidade INT NOT NULL CHECK (quantidade > 0),
    valorUnitarioPraticado NUMERIC(10, 2) NOT NULL CHECK (valorUnitarioPraticado >= 0),
    PRIMARY KEY (numeroOS, codigoDaPeca)
);

-- 9. Tabela Associativa: Serviços realizados na OS
CREATE TABLE ServicoOS (
    numeroOS INT NOT NULL REFERENCES OrdemServico(numeroOS) ON DELETE CASCADE,
    codigoDoServico INT NOT NULL REFERENCES Servicos(codigoDoServico),
    codigoDoTecnico INT NOT NULL REFERENCES Tecnico(codigoDoTecnico),
    valorServicoPraticado NUMERIC(10, 2) NOT NULL CHECK (valorServicoPraticado >= 0),
    PRIMARY KEY (numeroOS, codigoDoServico, codigoDoTecnico)
);

-- Usuário administrador inicial para acesso ao sistema
INSERT INTO Funcionario (nome, cpf, login, senha, primeiroAcesso)
VALUES ('Administrador', '12345678901', 'admin', '123456', FALSE)
ON CONFLICT (login) DO NOTHING;