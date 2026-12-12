// Aplicamos el tema antes de mostrar la página.
const html = document.documentElement;
html.dataset.bsTheme = localStorage.getItem('theme') === 'light' ? 'light' : 'dark';

function init() {
    // Modo oscuro
    const btn = document.getElementById("modeDark");
    const icon = document.getElementById("modeIcon");

    function actualizarTema() {
        const oscuro = html.dataset.bsTheme === "dark";
        icon.className = oscuro ? "bi bi-sun" : "bi bi-moon-stars";
    }

    actualizarTema();
    btn.addEventListener("click", function () {
        html.dataset.bsTheme = html.dataset.bsTheme === "dark" ? "light" : "dark";
        localStorage.setItem("theme", html.dataset.bsTheme);
        actualizarTema();
    });

    // Barra lateral
    const mobileToggleBtn = document.getElementById("sidebarToggle");
    const desktopCollapseBtn = document.getElementById("desktopSidebarCollapse");
    const sidebar = document.getElementById("agroSidebar");
    const backdrop = document.getElementById("sidebarBackdrop");
    const STATE_KEY = "sidebar_collapsed";

    const movil = window.matchMedia("(max-width: 991.98px)");

    function actualizarBarra() {
        const cerrada = document.body.classList.contains("sidebar-collapsed");
        const texto = cerrada ? "Ampliar menú" : "Contraer menú";
        desktopCollapseBtn.title = texto;
        desktopCollapseBtn.setAttribute("aria-expanded", !cerrada);
    }

    function mostrarMenu(abierto) {
        sidebar.classList.toggle("show", abierto);
        backdrop.classList.toggle("show", abierto);
        mobileToggleBtn.setAttribute("aria-expanded", abierto);
        for (const zona of document.querySelectorAll("body > header, body > main, body > footer")) {
            zona.inert = abierto;
        }
        if (abierto) sidebar.querySelector("a").focus();
        else if (movil.matches) mobileToggleBtn.focus();
    }

    function ajustarPantalla() {
        const cerrada = localStorage.getItem(STATE_KEY) === "true";
        document.body.classList.toggle("sidebar-collapsed", !movil.matches && cerrada);
        if (sidebar.classList.contains("show")) mostrarMenu(false);
        actualizarBarra();
    }

    ajustarPantalla();
    movil.addEventListener("change", ajustarPantalla);
    desktopCollapseBtn.addEventListener("click", function () {
        const cerrada = document.body.classList.toggle("sidebar-collapsed");
        localStorage.setItem(STATE_KEY, cerrada);
        actualizarBarra();
    });

    mobileToggleBtn.addEventListener("click", () => mostrarMenu(true));
    backdrop.addEventListener("click", () => mostrarMenu(false));
    document.getElementById("cerrarMenu").addEventListener("click", () => mostrarMenu(false));
    document.addEventListener("keydown", function (evento) {
        if (evento.key === "Escape" && sidebar.classList.contains("show")) mostrarMenu(false);
    });

    // Evitamos repetir el botón de la página en los accesos rápidos.
    const accionPagina = document.querySelector('.panel-cabecera .panel-accion');
    for (const enlace of document.querySelectorAll('.menu-atajos a')) {
        const mismaPagina = enlace.pathname === location.pathname && enlace.search === location.search;
        if (mismaPagina || enlace.pathname === accionPagina?.pathname) {
            enlace.remove();
        }
    }

    // Conservamos los filtros al consultar o editar un registro.
    for (const enlace of document.querySelectorAll('.volver-lista')) {
        enlace.search = location.search;
    }
    // Confirmación de borrado
    document.addEventListener('click', function (e) {

        const btn = e.target.closest('button[data-modal-url]');
        if (!btn) return;

        const url = btn.getAttribute('data-modal-url');

        const deleteForm = document.getElementById('deleteForm');
        const deleteModal = document.getElementById('deleteModal');

        if (deleteForm && deleteModal) {
            document.getElementById('registroEliminar').textContent = btn.dataset.nombre;
            deleteForm.setAttribute('action', url);
            document.body.appendChild(deleteModal);
            bootstrap.Modal.getOrCreateInstance(deleteModal).show();
        }
    });

    // Filtros de búsqueda
    const formulario = document.getElementById('filtros');
    const resultados = document.getElementById('resultados');
    let temporizador;
    let peticionEnCurso;
    function actualizarResultados() {
        clearTimeout(temporizador); // cada pulsación reinicia la espera
        temporizador = setTimeout(async () => {
            peticionEnCurso?.abort(); // cancela la petición anterior
            peticionEnCurso = new AbortController();
            const parametros = new URLSearchParams(new FormData(formulario));
            try {
                const respuesta = await fetch(`${formulario.dataset.urlBuscar}?${parametros}`,
                    { signal: peticionEnCurso.signal });
                if (!respuesta.ok) throw new Error('No se pudo actualizar la lista');
                resultados.innerHTML = await respuesta.text();
                history.replaceState(null, '', `?${parametros}`);
            } catch (error) {
                if (error.name !== 'AbortError') console.error(error);
            }
        }, 300);
    }

    if (formulario) {
        formulario.addEventListener('input', actualizarResultados);
        formulario.addEventListener('submit', (e) => {
            e.preventDefault();
            actualizarResultados();
        });
    }

}

document.addEventListener("DOMContentLoaded", init);
