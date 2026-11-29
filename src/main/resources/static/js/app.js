
function init() {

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


}

window.onload = init;