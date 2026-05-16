// Date
    const now = new Date();
    const opts = { weekday:'long', day:'2-digit', month:'long', year:'numeric' };
    const dateStr = now.toLocaleDateString('pt-BR', opts);
    document.getElementById('currentDate').textContent =
        now.toLocaleDateString('pt-BR', { day:'2-digit', month:'2-digit', year:'numeric' });
    const lbl = document.getElementById('dateLabel');
    if (lbl && !lbl.textContent.trim()) lbl.textContent = dateStr;

    // Mobile sidebar
    const hamburger = document.getElementById('hamburger');
    const sidebar    = document.getElementById('sidebar');
    hamburger?.addEventListener('click', () => sidebar.classList.toggle('open'));
    document.addEventListener('click', e => {
        if (window.innerWidth <= 900 && !sidebar.contains(e.target) && e.target !== hamburger)
            sidebar.classList.remove('open');
    });

    // Mini bar chart (demo data — substituir por th:data-values)
    const days   = ['Seg','Ter','Qua','Qui','Sex','Sáb','Dom'];
    const values = [28, 42, 35, 51, 38, 62, 47];
    const max    = Math.max(...values);
    const container = document.getElementById('chartBars');
    if (container) {
        values.forEach((v, i) => {
            const pct = Math.round((v / max) * 100);
            container.innerHTML += `
                <div class="bar-wrap">
                    <div class="bar ${i === 5 ? 'fill' : ''}" style="height:${pct}%" title="${v} vendas"></div>
                    <span class="bar-label">${days[i]}</span>
                </div>`;
        });
    }