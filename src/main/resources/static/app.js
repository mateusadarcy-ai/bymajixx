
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

function formatearFecha(fecha, hora) {
  if (!fecha) return "";
  const d = new Date(fecha + "T" + (hora || "00:00"));
  if (isNaN(d)) return fecha;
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
      const cliente = c.cliente ?? {};
      const tr = document.createElement("tr");
      tr.innerHTML = `
        <td>${cliente.nombre ?? ""} ${cliente.apellido ?? ""}</td>
        <td><span class="etiqueta">${c.tipoServicio ?? ""}</span></td>
        <td>${formatearFecha(c.fecha, c.hora)}</td>
        <td>${cliente.barrio ?? ""}</td>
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

  // El backend espera el cliente anidado, no los campos sueltos
  const cuerpo = {
    fecha: datos.fecha,
    hora: datos.hora,
    domicilio: datos.domicilio,
    tipoServicio: datos.tipoServicio,
    observaciones: datos.observaciones,
    cliente: {
      nombre: datos.nombre,
      apellido: datos.apellido,
      correo: datos.correo,
      telefono: datos.telefono,
      localidad: datos.localidad,
      barrio: datos.barrio
    }
  };

  const url = id ? `${API}/${id}` : API;
  const metodo = id ? "PUT" : "POST";

  try {
    const res = await fetch(url, {
      method: metodo,
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(cuerpo)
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
    const cliente = c.cliente ?? {};
    form.id.value = c.id;
    form.nombre.value = cliente.nombre ?? "";
    form.apellido.value = cliente.apellido ?? "";
    form.correo.value = cliente.correo ?? "";
    form.telefono.value = cliente.telefono ?? "";
    form.tipoServicio.value = c.tipoServicio ?? "";
    form.tecnica.value = c.tipoServicio ?? "";
    form.fecha.value = c.fecha ?? "";
    form.hora.value = c.hora ?? "";
    form.localidad.value = cliente.localidad ?? "";
    form.barrio.value = cliente.barrio ?? "";
    form.domicilio.value = c.domicilio ?? "";
    form.observaciones.value = c.observaciones ?? "";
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
