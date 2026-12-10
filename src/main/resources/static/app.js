// Cambia esta ruta por la de tu controlador
const API = "/api/citas";

const tbody = document.querySelector("#tabla tbody");
const form = document.querySelector("#form");
const mensaje = document.querySelector("#mensaje");
const vacio = document.querySelector("#vacio");
const tituloForm = document.querySelector("#tituloForm");
const btnCancelar = document.querySelector("#cancelar");

function aviso(texto, tipo = "ok") {
  mensaje.textContent = texto;
  mensaje.className = "mensaje " + tipo;
  setTimeout(() => { mensaje.textContent = ""; }, 4000);
}

function formatearFecha(valor) {
  if (!valor) return "";
  const d = new Date(valor);
  if (isNaN(d)) return valor;
  return d.toLocaleString("es-CO", {
    day: "2-digit", month: "short", hour: "2-digit", minute: "2-digit"
  });
}

async function cargar() {
  try {
    const res = await fetch(API);
    if (!res.ok) throw new Error("Error " + res.status);
    const datos = await res.json();
    tbody.innerHTML = "";
    vacio.classList.toggle("oculto", datos.length > 0);

    datos.forEach(c => {
      const tr = document.createElement("tr");
      tr.innerHTML = `
        <td>${c.nombre ?? ""}</td>
        <td><span class="etiqueta">${c.servicio ?? ""}</span></td>
        <td>${formatearFecha(c.fecha)}</td>
        <td>${c.barrio ?? ""}</td>
        <td>
          <button class="mini editar" data-editar='${JSON.stringify(c).replace(/'/g, "&#39;")}'>Editar</button>
          <button class="mini" data-borrar="${c.id}">Eliminar</button>
        </td>`;
      tbody.appendChild(tr);
    });
  } catch (e) {
    aviso("No se pudo cargar la lista: " + e.message, "error");
  }
}

form.addEventListener("submit", async e => {
  e.preventDefault();
  const datos = Object.fromEntries(new FormData(form));
  const id = datos.id;
  delete datos.id;

  const url = id ? `${API}/${id}` : API;
  const metodo = id ? "PUT" : "POST";

  try {
    const res = await fetch(url, {
      method: metodo,
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(datos)
    });
    if (!res.ok) throw new Error("Error " + res.status);
    aviso(id ? "Cita actualizada" : "Cita agendada");
    resetForm();
    cargar();
  } catch (err) {
    aviso("No se pudo guardar: " + err.message, "error");
  }
});

tbody.addEventListener("click", async e => {
  const btnEditar = e.target.closest("[data-editar]");
  const btnBorrar = e.target.closest("[data-borrar]");

  if (btnEditar) {
    const c = JSON.parse(btnEditar.dataset.editar);
    form.id.value = c.id;
    form.nombre.value = c.nombre ?? "";
    form.servicio.value = c.servicio ?? "";
    form.fecha.value = c.fecha ? c.fecha.slice(0, 16) : "";
    form.barrio.value = c.barrio ?? "";
    tituloForm.textContent = "Editar cita";
    btnCancelar.classList.remove("oculto");
    window.scrollTo({ top: document.body.scrollHeight, behavior: "smooth" });
  }

  if (btnBorrar) {
    if (!confirm("¿Eliminar esta cita?")) return;
    try {
      const res = await fetch(`${API}/${btnBorrar.dataset.borrar}`, { method: "DELETE" });
      if (!res.ok) throw new Error("Error " + res.status);
      aviso("Cita eliminada");
      cargar();
    } catch (err) {
      aviso("No se pudo eliminar: " + err.message, "error");
    }
  }
});

function resetForm() {
  form.reset();
  form.id.value = "";
  tituloForm.textContent = "Nueva cita";
  btnCancelar.classList.add("oculto");
}

btnCancelar.addEventListener("click", resetForm);

cargar();

