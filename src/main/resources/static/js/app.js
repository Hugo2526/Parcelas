
function init() {



    // Modo oscuro
    const html = document.documentElement;
    const btn = document.getElementById("modeDark");
    const icon = document.getElementById("modeIcon");

    btn.addEventListener("click", function () {
        let theme = html.getAttribute("data-bs-theme") === "dark" ? "light" : "dark";

        html.setAttribute("data-bs-theme", theme);
        localStorage.setItem("theme", theme);


        icon.className = theme === "dark"
            ? "bi bi-sun-fill text-warning"
            : "bi bi-moon-stars-fill";
    });



    // Sidebar
    const mobileToggleBtn = document.getElementById("sidebarToggle");
    const desktopCollapseBtn = document.getElementById("desktopSidebarCollapse");
    const sidebar = document.getElementById("agroSidebar");
    const backdrop = document.getElementById("sidebarBackdrop");
    const STATE_KEY = "sidebar_collapsed";

    if (!sidebar) {
        return;
    }

    if (localStorage.getItem(STATE_KEY) === "true" && window.innerWidth >= 992) {
        document.body.classList.add("sidebar-collapsed");
    }

    const toggleDesktopCollapse = () => {
        document.body.classList.toggle("sidebar-collapsed");
        const isCollapsed = document.body.classList.contains("sidebar-collapsed");
        localStorage.setItem(STATE_KEY, isCollapsed);
    };

    if (desktopCollapseBtn) {
        desktopCollapseBtn.addEventListener("click", toggleDesktopCollapse);
    }


    const closeMobileMenu = () => {
        sidebar.classList.remove("show");
        if (backdrop) backdrop.classList.remove("show");
    };

    if (mobileToggleBtn) {
        mobileToggleBtn.addEventListener("click", () => {
            sidebar.classList.toggle("show");
            if (backdrop) backdrop.classList.toggle("show");
        });
    }

    if (backdrop) {
        backdrop.addEventListener("click", closeMobileMenu);
    }


    document.addEventListener('click', function (e) {

        const btn = e.target.closest('button[data-modal-url]');
        if (!btn) return;

        const url = btn.getAttribute('data-modal-url');

        const deleteForm = document.getElementById('deleteForm');
        const deleteModal = document.getElementById('deleteModal');

        if (deleteForm && deleteModal) {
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
                console.log(`${formulario.dataset.urlBuscar}?${parametros}`)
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

window.onload = init;