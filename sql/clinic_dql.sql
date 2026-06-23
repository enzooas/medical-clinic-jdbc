SET search_path TO clinica;

-- 1. Todos os agendamentos (com nomes)
SELECT
    a.id,
    p.nome  AS paciente,
    pr.nome AS profissional,
    e.nome  AS especialidade,
    c.nome  AS colaborador,
    a.data_hora,
    a.status
FROM agendamento a
INNER JOIN paciente p      ON p.id = a.id_paciente
INNER JOIN profissional pr ON pr.id = a.id_profissional
INNER JOIN especialidade e ON e.id = pr.id_especialidade
INNER JOIN colaborador c   ON c.id = a.id_colaborador
ORDER BY a.data_hora;

-- 2. Pacientes cadastrados
SELECT id, nome, cpf, data_nasc, sexo, telefone, email
FROM paciente
ORDER BY nome;

-- 3. Colaboradores
SELECT id, nome, cpf, cargo, telefone
FROM colaborador
ORDER BY nome;

-- 4. Profissionais de saúde
SELECT
	pr.id,
	pr.nome,
	pr.conselho_tipo || '-' || pr.conselho_num AS conselho,
    e.nome AS especialidade,
	pr.telefone
FROM profissional pr
INNER JOIN especialidade e ON e.id = pr.id_especialidade
ORDER BY pr.nome;

-- 5. Prontuário completo de um paciente (filtrar pelo ID)
SELECT
    con.id,
    pat.nome         AS paciente,
    pron.dt_abertura,
    pron.observacoes AS obs_geral,
    con.dt_consulta,
    con.anamnese,
    con.diagnostico,
    con.tratamento
FROM prontuario pron
INNER JOIN paciente pat ON pat.id  = pron.id_paciente
INNER JOIN consulta con ON con.id_prontuario = pron.id
WHERE pron.id_paciente = 1   -- trocar pelo id desejado
ORDER BY con.dt_consulta;

-- 6. Resultado de exames de uma consulta (filtrar pelo ID)
SELECT
    te.nome AS tipo_exame,
    ex.descricao,
    ex.resultado,
    ex.dt_resultado,
    ex.status
FROM exame ex
INNER JOIN tipo_exame te ON te.id = ex.id_tipo_exame
WHERE ex.id_consulta = 1;   -- trocar pelo id da consulta

-- 7. Receita de uma consulta (filtrar pelo ID)
SELECT
    r.dt_emissao,
    r.validade,
	m.nome AS medicamento,
    ir.posologia,
    ir.quantidade
FROM receita r
INNER JOIN item_receita ir ON ir.id_receita = r.id
INNER JOIN medicamento  m  ON m.id = ir.id_medicamento
WHERE r.id_consulta = 2;

-- 8. Todas as consultas do mês atual
SELECT
    con.id,
    con.dt_consulta,
    pat.nome AS paciente,
    pr.nome  AS profissional,
    con.diagnostico
FROM consulta con
INNER JOIN agendamento ag  ON ag.id  = con.id_agendamento
INNER JOIN paciente pat    ON pat.id = ag.id_paciente
INNER JOIN profissional pr ON pr.id  = ag.id_profissional
WHERE DATE_TRUNC('month', con.dt_consulta) = DATE_TRUNC('month', CURRENT_DATE)
ORDER BY con.dt_consulta;

-- 9. Consultas por mês
SELECT
    con.id,
    con.dt_consulta,
    pat.nome AS paciente,
    pr.nome  AS profissional,
    con.diagnostico
FROM consulta con
INNER JOIN agendamento ag  ON ag.id = con.id_agendamento
INNER JOIN paciente pat    ON pat.id = ag.id_paciente
INNER JOIN profissional pr ON pr.id = ag.id_profissional
WHERE EXTRACT(MONTH FROM con.dt_consulta) = 10
  AND EXTRACT(YEAR  FROM con.dt_consulta) = 2025
ORDER BY con.dt_consulta;

-- 10. Pacientes e seus prontuários
SELECT
    p.id,
    p.nome,
    pr.id AS prontuario,
    pr.dt_abertura
FROM paciente p
INNER JOIN prontuario pr ON pr.id_paciente = p.id;

-- 11. Consultas por profissional
SELECT
    prof.nome,
    COUNT(*) AS total_consultas
FROM consulta c
INNER JOIN agendamento ag    ON ag.id = c.id_agendamento
INNER JOIN profissional prof ON prof.id = ag.id_profissional
GROUP BY prof.nome
ORDER BY total_consultas DESC;

-- 12. Exames por tipo
SELECT
    te.nome,
    COUNT(*) AS quantidade
FROM exame e
INNER JOIN tipo_exame te ON te.id = e.id_tipo_exame
GROUP BY te.nome
ORDER BY quantidade DESC;

-- 13. Fluxo do atendimento
SELECT
    p.nome AS paciente,
    pr.nome AS profissional,
    a.data_hora,
    c.dt_consulta,
    c.diagnostico
FROM consulta c
INNER JOIN agendamento a   ON a.id = c.id_agendamento
INNER JOIN paciente p      ON p.id = a.id_paciente
INNER JOIN profissional pr ON pr.id = a.id_profissional
ORDER BY c.dt_consulta;