const API_URL = "http://localhost:8085/tarefas";
const form = document.querySelector("#task-form");
const list = document.querySelector("#task-list");
const filter = document.querySelector("#status-filter");
const message = document.querySelector("#message");

async function request(url, options = {}) {
    const response = await fetch(url, {
        headers: { "Content-Type": "application/json", ...options.headers },
        ...options
    });
    if (!response.ok) {
        const error = await response.json().catch(() => ({}));
        throw new Error(error.mensagem || "Não foi possível concluir a operação.");
    }
    return response.status === 204 ? null : response.json();
}

async function loadTasks() {
    try {
        const query = filter.value ? `?status=${filter.value}` : "";
        renderTasks(await request(`${API_URL}${query}`));
        showMessage("");
    } catch (error) {
        showMessage(error.message);
    }
}

function renderTasks(tasks) {
    if (!tasks.length) {
        list.innerHTML = '<div class="empty">Nenhuma tarefa encontrada.</div>';
        return;
    }
    list.innerHTML = tasks.map(task => `
        <article class="task">
            <header>
                <h2>${escapeHtml(task.titulo)}</h2>
                <span class="badge">${formatStatus(task.status)}</span>
            </header>
            <p>${escapeHtml(task.descricao || "Sem descrição")}</p>
            <div class="actions">
                <button onclick="changeStatus(${task.id}, 'EM_ANDAMENTO')">Iniciar</button>
                <button onclick="changeStatus(${task.id}, 'CONCLUIDA')">Concluir</button>
                <button onclick="editTask(${task.id})">Editar</button>
                <button class="danger" onclick="removeTask(${task.id})">Remover</button>
            </div>
        </article>
    `).join("");
}

form.addEventListener("submit", async event => {
    event.preventDefault();
    try {
        await request(API_URL, {
            method: "POST",
            body: JSON.stringify({
                titulo: document.querySelector("#title").value,
                descricao: document.querySelector("#description").value,
                status: "PENDENTE"
            })
        });
        form.reset();
        showMessage("Tarefa adicionada.");
        await loadTasks();
    } catch (error) {
        showMessage(error.message);
    }
});

async function changeStatus(id, status) {
    try {
        const task = await request(`${API_URL}/${id}`);
        await updateTask(id, { ...task, status });
    } catch (error) {
        showMessage(error.message);
    }
}

async function editTask(id) {
    try {
        const task = await request(`${API_URL}/${id}`);
        const titulo = prompt("Título da tarefa:", task.titulo);
        if (titulo === null) return;
        const descricao = prompt("Descrição da tarefa:", task.descricao || "");
        if (descricao === null) return;
        await updateTask(id, { titulo, descricao, status: task.status });
    } catch (error) {
        showMessage(error.message);
    }
}

async function updateTask(id, task) {
    try {
        await request(`${API_URL}/${id}`, { method: "PUT", body: JSON.stringify(task) });
        await loadTasks();
    } catch (error) {
        showMessage(error.message);
    }
}

async function removeTask(id) {
    if (!confirm("Remover esta tarefa?")) return;
    try {
        await request(`${API_URL}/${id}`, { method: "DELETE" });
        await loadTasks();
    } catch (error) {
        showMessage(error.message);
    }
}

function formatStatus(status) {
    return { PENDENTE: "Pendente", EM_ANDAMENTO: "Em andamento", CONCLUIDA: "Concluída" }[status];
}

function escapeHtml(value) {
    const element = document.createElement("div");
    element.textContent = value;
    return element.innerHTML;
}

function showMessage(text) { message.textContent = text; }
filter.addEventListener("change", loadTasks);
loadTasks();
