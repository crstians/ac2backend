const API_URL = 'http://localhost:8080/api/projeto';

const formProjeto = document.getElementById('form-projeto');
const tabelaProjetos = document.getElementById('tabela-projetos');

async function listarProjetos() {
    try {
        const response = await fetch(API_URL);
        if (!response.ok) {
            throw new Error('Erro ao buscar projetos');
        }
        const projetos = await response.json();

        tabelaProjetos.innerHTML = '';

        if (projetos.length === 0) {
            tabelaProjetos.innerHTML = '<tr><td colspan="5">Nenhum projeto cadastrado.</td></tr>';
            return;
        }

        projetos.forEach(projeto => {
            const tr = document.createElement('tr');

            const nomesFuncionarios = projeto.funcionarios.map(func => func.nome).join(', ');

            tr.innerHTML = `
                <td>${projeto.id}</td>
                <td>${projeto.descricao}</td>
                <td>${projeto.dataInicio}</td>
                <td>${projeto.dataFim}</td>
                <td>${nomesFuncionarios || 'Nenhum'}</td>
            `;
            tabelaProjetos.appendChild(tr);
        });
    } catch (error) {
        console.error('Falha ao listar projetos:', error);
        tabelaProjetos.innerHTML = `<tr><td colspan="5">Erro ao carregar projetos. Verifique o console.</td></tr>`;
    }
}

async function adicionarProjeto(event) {
    event.preventDefault();

    const descricao = document.getElementById('descricao').value;
    const dataInicio = document.getElementById('dataInicio').value;
    const dataFim = document.getElementById('dataFim').value;

    const novoProjeto = {
        descricao,
        dataInicio,
        dataFim
    };

    try {
        const response = await fetch(API_URL, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(novoProjeto)
        });

        if (!response.ok) {
            const erroData = await response.json();
            throw new Error(erroData.errors.join('\n'));
        }

        formProjeto.reset();
        listarProjetos();
        alert('Projeto adicionado com sucesso!');

    } catch (error) {
        console.error('Falha ao adicionar projeto:', error);
        alert(`Erro ao adicionar projeto: ${error.message}`);
    }
}

formProjeto.addEventListener('submit', adicionarProjeto);

listarProjetos();