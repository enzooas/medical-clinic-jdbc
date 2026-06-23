SET search_path TO clinica;

INSERT INTO endereco (logradouro, numero, bairro, cidade, uf, cep)
VALUES ('Av. Tancredo Neves',   '1109', 'Caminho das Árvores', 'Salvador', 'BA', '41820020'),
       ('Rua das Flores',       '200',  'Pernambués',          'Salvador', 'BA', '41810010'),
       ('Rua da Paz',           '33',   'Graça',               'Salvador', 'BA', '40150130'),
       ('Av. ACM',              '500',  'Iguatemi',            'Salvador', 'BA', '41745000'),
       ('Rua Barão de Itapoan', '77',   'Barra',               'Salvador', 'BA', '40140110');

INSERT INTO especialidade (nome)
VALUES ('Clínica Geral'),
       ('Cardiologia'),
       ('Pediatria'),
       ('Ortopedia'),
       ('Dermatologia');

INSERT INTO tipo_exame (nome, descricao)
VALUES('Hemograma',   'Exame de sangue'),
      ('Raio-X',      'Exame de imagem'),
	  ('Glicemia',    'Exame de glicose'),
	  ('Ressonância', 'Exame de imagem avançado');

INSERT INTO medicamento (nome, principio_ativo, concentracao, forma_farm)
VALUES ('Paracetamol',  'Paracetamol',  '750 mg', 'Comprimido'),
       ('Losartana',    'Losartana',    '50 mg',  'Comprimido'),
       ('Metformina',   'Metformina',   '500 mg', 'Comprimido'),
       ('Betametasona', 'Betametasona', '0,05%',  'Creme');

INSERT INTO profissional (nome, cpf, conselho_num, conselho_tipo, id_especialidade, telefone, email, id_endereco)
VALUES ('Dra. Ana Souza',   '11122233344', 'BA-12345', 'CRM', 1, '71999990001', 'ana.souza@clinica.com',   3),
       ('Dr. Carlos Lima',  '22233344455', 'BA-22222', 'CRM', 2, '71999990002', 'carlos.lima@clinica.com', 4),
       ('Dra. Paula Rocha', '33344455566', 'BA-33333', 'CRM', 3, '71999990003', 'paula.rocha@clinica.com', 5);

INSERT INTO colaborador (nome, cpf, cargo, telefone, email, id_endereco)
VALUES ('João Atendente',  '44455566677', 'Recepcionista', '71988880001', 'joao@clinica.com',  1),
       ('Maria Secretária','55566677788', 'Recepcionista', '71988880002', 'maria@clinica.com', 2);

INSERT INTO paciente (nome, cpf, data_nasc, sexo, telefone, email, id_endereco)
VALUES ('Lucas Pereira',    '66677788899', '1990-05-12', 'M', '71977770001', 'lucas@email.com',    1),
       ('Fernanda Costa',   '77788899900', '1985-08-23', 'F', '71977770002', 'fernanda@email.com', 2),
       ('Roberto Alves',    '88899900011', '1970-01-30', 'M', '71977770003', 'roberto@email.com',  3),
       ('Camila Nascimento','99900011122', '2000-11-15', 'F', '71977770004', 'camila@email.com',   4),
       ('Marcos Oliveira',  '10011122233', '1955-03-07', 'M', '71977770005', 'marcos@email.com',   5);

INSERT INTO agendamento (id_paciente, id_profissional, id_colaborador, data_hora, status)
VALUES (1, 1, 1, '2025-10-01 08:00:00', 'REALIZADO'),
       (2, 2, 1, '2025-10-03 09:30:00', 'REALIZADO'),
       (3, 1, 2, '2025-10-05 14:00:00', 'REALIZADO'),
       (4, 3, 2, '2025-10-07 10:00:00', 'REALIZADO'),
       (5, 2, 1, '2025-10-10 15:00:00', 'AGENDADO'),
       (1, 2, 1, '2025-10-15 16:00:00', 'CONFIRMADO');
	   
INSERT INTO prontuario (id_paciente, observacoes) 
VALUES (1, 'Paciente sem histórico relevante.'),
       (2, 'Hipertensão controlada.'),
       (3, 'Diabetes tipo 2.'),
       (4, 'Saudável.'),
       (5, 'Histórico de infarto em 2015.');

INSERT INTO consulta (id_agendamento, id_prontuario, dt_consulta, anamnese, diagnostico, tratamento)
VALUES (1, 1, '2025-10-01 08:15:00', 'Dor de cabeça há 3 dias.',      'Cefaleia tensional',        'Repouso e analgésico.'),
       (2, 2, '2025-10-03 09:45:00', 'Dor torácica leve ao esforço.', 'Investigação cardiológica', 'Solicitado exame complementar.'),
       (3, 3, '2025-10-05 14:20:00', 'Glicemia elevada.',             'Diabetes descompensado',    'Ajuste medicamentoso.'),
       (4, 4, '2025-10-07 10:30:00', 'Dor lombar persistente.',       'Lombalgia',                 'Solicitada ressonância.');
 
INSERT INTO exame (id_consulta, id_tipo_exame, descricao, resultado, dt_resultado, status)
VALUES (1, 1, 'Hemograma completo',           'Sem alterações',               '2025-10-02', 'RESULTADO_DISPONIVEL'),
       (2, 2, 'Raio-X de tórax',              'Sem alterações radiológicas',  '2025-10-04', 'RESULTADO_DISPONIVEL'),
       (3, 3, 'Glicemia de jejum',            '230 mg/dL',                    '2025-10-06', 'RESULTADO_DISPONIVEL'),
       (4, 4, 'Ressonância magnética lombar', NULL,                           NULL,         'SOLICITADO');

INSERT INTO receita (id_consulta, dt_emissao, validade)
VALUES (1, '2025-10-01', 30),
       (2, '2025-10-03', 30),
       (3, '2025-10-05', 30);

INSERT INTO item_receita (id_receita, id_medicamento, posologia, quantidade)
VALUES (1, 1, '1 comprimido a cada 8h',     15),
       (2, 1, '1 comprimido se houver dor', 10),
       (2, 2, '1 comprimido pela manhã',    30),
       (3, 3, '1 comprimido 2x ao dia',     60);
	   