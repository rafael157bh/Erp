// Toggle password visibility
    const togglePw = document.getElementById('togglePw');
    const pwInput  = document.getElementById('password');
    const eyeIcon  = document.getElementById('eyeIcon');

    const eyeOpen = `<path d="M1 7.5S3.5 3 7.5 3 14 7.5 14 7.5 11.5 12 7.5 12 1 7.5 1 7.5Z" stroke="currentColor" stroke-width="1.3"/><circle cx="7.5" cy="7.5" r="1.8" stroke="currentColor" stroke-width="1.3"/>`;
    const eyeClosed = `<path d="M2 2L13 13M6.5 6.6a1.8 1.8 0 0 0 2.4 2.6M4.2 4.4C2.7 5.4 1.5 7 1.5 7.5s2.5 4.5 6 4.5c1.1 0 2.1-.3 3-.8M7.5 3C11 3 13.5 7 13.5 7.5c0 .3-.4 1-1 1.8" stroke="currentColor" stroke-width="1.3" stroke-linecap="round"/>`;

    togglePw.addEventListener('click', () => {
        const isHidden = pwInput.type === 'password';
        pwInput.type = isHidden ? 'text' : 'password';
        eyeIcon.innerHTML = isHidden ? eyeClosed : eyeOpen;
    });

    // Loading state on submit
    const form      = document.getElementById('loginForm');
    const submitBtn = document.getElementById('submitBtn');

    form.addEventListener('submit', (e) => {
        const user = document.getElementById('username').value.trim();
        const pass = pwInput.value.trim();

        if (!user || !pass) {
            e.preventDefault();
            if (!user) document.getElementById('username').classList.add('error-state');
            if (!pass) pwInput.classList.add('error-state');
            return;
        }

        submitBtn.classList.add('loading');
    });

    // Remove error state on focus
    document.querySelectorAll('.field-input').forEach(el => {
        el.addEventListener('focus', () => el.classList.remove('error-state'));
    });

    // Mostrar alerta JS puro (para demo sem servidor)
    const urlParams = new URLSearchParams(window.location.search);
    if (urlParams.has('error')) {
        const alert = document.getElementById('loginAlert');
        if (alert) {
            alert.style.display = 'flex';
            alert.classList.add('visible');
        }
    }