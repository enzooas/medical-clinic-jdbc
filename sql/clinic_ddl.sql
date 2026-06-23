DROP SCHEMA IF EXISTS clinica CASCADE;
CREATE SCHEMA clinica;
SET search_path TO clinica;

CREATE TABLE endereco (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    logradouro VARCHAR(200) NOT NULL,
    numero VARCHAR(10) NOT NULL,
    complemento VARCHAR(100),
    bairro VARCHAR(100) NOT NULL,
    cidade VARCHAR(100) NOT NULL,
    uf CHAR(2) NOT NULL,
    cep CHAR(8) NOT NULL
);

CREATE TABLE especialidade (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE tipo_exame (
	id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	nome VARCHAR(100) NOT NULL,
	descricao TEXT
);

CREATE TABLE medicamento (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    principio_ativo VARCHAR(150),
    concentracao VARCHAR(50),
    forma_farm VARCHAR(50)
);

CREATE TABLE paciente (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    id_endereco INTEGER,
	nome VARCHAR(150) NOT NULL,
    cpf CHAR(11) NOT NULL UNIQUE,
    data_nasc DATE NOT NULL,
    sexo CHAR(1) NOT NULL CHECK (sexo IN ('M','F','O')),
    telefone VARCHAR(20),
    email VARCHAR(150),
	FOREIGN KEY (id_endereco) REFERENCES endereco(id)
);

CREATE TABLE colaborador (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    id_endereco INTEGER,
	nome VARCHAR(150) NOT NULL,
    cpf CHAR(11) NOT NULL UNIQUE,
    cargo VARCHAR(80) NOT NULL,
    telefone VARCHAR(20),
    email VARCHAR(150),
	FOREIGN KEY (id_endereco) REFERENCES endereco(id)
);

CREATE TABLE profissional (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    id_endereco INTEGER,
	id_especialidade INTEGER NOT NULL,
	nome VARCHAR(150) NOT NULL,
    cpf CHAR(11) NOT NULL UNIQUE,
    conselho_num VARCHAR(20) NOT NULL,
    conselho_tipo VARCHAR(10) NOT NULL,
    telefone VARCHAR(20),
    email VARCHAR(150), 
	FOREIGN KEY (id_endereco) REFERENCES endereco(id),
	FOREIGN KEY (id_especialidade) REFERENCES especialidade(id)
);

CREATE TABLE agendamento (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    id_paciente INTEGER NOT NULL,
    id_profissional INTEGER NOT NULL,
    id_colaborador INTEGER NOT NULL,
    data_hora TIMESTAMP NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'AGENDADO'
    	CHECK (status IN ('AGENDADO','CONFIRMADO','CANCELADO','REALIZADO')),
    observacao TEXT,
	FOREIGN KEY (id_paciente) REFERENCES paciente(id),
	FOREIGN KEY (id_profissional) REFERENCES profissional(id),
	FOREIGN KEY (id_colaborador) REFERENCES colaborador(id)
);

CREATE TABLE prontuario (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    id_paciente INTEGER NOT NULL UNIQUE,
    dt_abertura DATE NOT NULL DEFAULT CURRENT_DATE,
    observacoes TEXT,
	FOREIGN KEY (id_paciente) REFERENCES paciente(id)
);

CREATE TABLE consulta (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    id_agendamento INTEGER NOT NULL UNIQUE,
    id_prontuario INTEGER NOT NULL,
    dt_consulta TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    anamnese TEXT,
    diagnostico TEXT,
    tratamento TEXT,
    observacoes TEXT,
	FOREIGN KEY (id_agendamento) REFERENCES agendamento(id),
	FOREIGN KEY (id_prontuario) REFERENCES prontuario(id)
);

CREATE TABLE exame (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    id_tipo_exame INTEGER NOT NULL,
	id_consulta INTEGER NOT NULL,
    descricao TEXT,
    resultado TEXT,
    dt_resultado DATE,
    status VARCHAR(20) NOT NULL DEFAULT 'SOLICITADO'
    	CHECK (status IN ('SOLICITADO','COLETADO','RESULTADO_DISPONIVEL')),
	FOREIGN KEY (id_tipo_exame) REFERENCES tipo_exame(id),
	FOREIGN KEY (id_consulta) REFERENCES consulta(id)
);

CREATE TABLE receita (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    id_consulta INTEGER NOT NULL UNIQUE,
    dt_emissao DATE NOT NULL DEFAULT CURRENT_DATE,
    validade INT NOT NULL DEFAULT 30,
    observacoes TEXT,
	FOREIGN KEY (id_consulta) REFERENCES consulta(id)
);

CREATE TABLE item_receita (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    id_receita INTEGER NOT NULL,
    id_medicamento INTEGER NOT NULL,
    posologia VARCHAR(200) NOT NULL,
    quantidade INT NOT NULL,
	FOREIGN KEY (id_receita) REFERENCES receita(id),
	FOREIGN KEY (id_medicamento) REFERENCES medicamento(id)
);

CREATE INDEX idx_agendamento_paciente
ON agendamento(id_paciente);

CREATE INDEX idx_consulta_prontuario
ON consulta(id_prontuario);

CREATE INDEX idx_exame_consulta
ON exame(id_consulta);

CREATE INDEX idx_receita_consulta
ON receita(id_consulta);
