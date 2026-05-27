const API_URL = "http://localhost:8080";

function mostrarResultado(dados) {
  document.getElementById("resultado").textContent =
    JSON.stringify(dados, null, 2);
}

async function cadastrarCurso() {

  const curso = {
    nome: document.getElementById("cursoNome").value,
    totalHoras: Number(document.getElementById("cursoHoras").value)
  };

  const resposta = await fetch(`${API_URL}/cursos`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(curso)
  });

  const dados = await resposta.json();

  mostrarResultado(dados);
}

async function cadastrarProfessor() {

  const professor = {
    nome: document.getElementById("professorNome").value,
    email: document.getElementById("professorEmail").value,
    area: document.getElementById("professorArea").value
  };

  const resposta = await fetch(`${API_URL}/professores`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(professor)
  });

  const dados = await resposta.json();

  mostrarResultado(dados);
}

async function cadastrarAluno() {

  const aluno = {
    nome: document.getElementById("alunoNome").value,
    email: document.getElementById("alunoEmail").value,
    matricula: document.getElementById("alunoMatricula").value
  };

  const resposta = await fetch(`${API_URL}/alunos`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(aluno)
  });

  const dados = await resposta.json();

  mostrarResultado(dados);
}

async function cadastrarAula() {

  const aula = {
    cursoId: Number(document.getElementById("aulaCursoId").value),
    titulo: document.getElementById("aulaTitulo").value,
    descricao: document.getElementById("aulaDescricao").value,
    ordem: Number(document.getElementById("aulaOrdem").value)
  };

  const resposta = await fetch(`${API_URL}/aulas`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(aula)
  });

  const dados = await resposta.json();

  mostrarResultado(dados);
}

async function cadastrarPremiacao() {

  const premiacao = {
    alunoId: Number(document.getElementById("premiacaoAlunoId").value),
    cursoId: Number(document.getElementById("premiacaoCursoId").value),
    pontos: Number(document.getElementById("premiacaoPontos").value),
    motivo: document.getElementById("premiacaoMotivo").value
  };

  const resposta = await fetch(`${API_URL}/premiacoes`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(premiacao)
  });

  const dados = await resposta.json();

  mostrarResultado(dados);
}

async function listarCursos() {

  const resposta = await fetch(`${API_URL}/cursos`);

  const dados = await resposta.json();

  mostrarResultado(dados);
}

async function listarProfessores() {

  const resposta = await fetch(`${API_URL}/professores`);

  const dados = await resposta.json();

  mostrarResultado(dados);
}

async function listarAlunos() {

  const resposta = await fetch(`${API_URL}/alunos`);

  const dados = await resposta.json();

  mostrarResultado(dados);
}

async function listarAulas() {

  const resposta = await fetch(`${API_URL}/aulas`);

  const dados = await resposta.json();

  mostrarResultado(dados);
}

async function listarPremiacoes() {

  const resposta = await fetch(`${API_URL}/premiacoes`);

  const dados = await resposta.json();

  mostrarResultado(dados);
}