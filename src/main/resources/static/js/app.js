// Globalne varijable
let token = null;
let refreshToken = null;
let userRole = null;
let username = null;

// DOM elementi
const loginSection = document.getElementById('loginSection');
const appContent = document.getElementById('appContent');
const adminPanel = document.getElementById('adminPanel');
const userInfo = document.getElementById('userInfo');
const addFormSection = document.getElementById('addFormSection');
const igrackeList = document.getElementById('igrackeList');
const loginError = document.getElementById('loginError');
const addError = document.getElementById('addError');
const addSuccess = document.getElementById('addSuccess');

// Login funkcija
window.login = async function() {
    const usernameInput = document.getElementById('username').value;
    const passwordInput = document.getElementById('password').value;

    if (!usernameInput || !passwordInput) {
        showAlert(loginError, 'Molimo unesite korisničko ime i lozinku', 'error');
        return;
    }

    try {
        const response = await fetch('/api/auth/login', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ username: usernameInput, password: passwordInput })
        });

        if (response.ok) {
            const data = await response.json();
            token = data.token;
            refreshToken = data.refreshToken;
            userRole = data.role;
            username = data.username;
            
            // Sačuvaj u localStorage za refresh
            localStorage.setItem('refreshToken', refreshToken);
            
            // Prikaži aplikaciju
            showApp();
        } else {
            showAlert(loginError, 'Pogrešno korisničko ime ili lozinka', 'error');
        }
    } catch (error) {
        showAlert(loginError, 'Greška pri povezivanju sa serverom', 'error');
    }
}

// Prikaz aplikacije nakon login-a
function showApp() {
    loginSection.style.display = 'none';
    appContent.style.display = 'block';
    
    // Postavi user info
    document.getElementById('userName').innerText = username;
    document.getElementById('userRole').innerText = userRole;
    
    // Ako je admin, prikaži admin panel i formu za dodavanje
    if (userRole === 'ADMIN') {
        adminPanel.style.display = 'block';
        addFormSection.style.display = 'block';
    }
    
    // Učitaj igračke
    loadIgracke();
    
    // Pokreni refresh token timer (svakih 50 minuta)
    startRefreshTimer();
}

// Odjava
window.logout = function() {
    token = null;
    refreshToken = null;
    userRole = null;
    username = null;
    localStorage.removeItem('refreshToken');
    
    loginSection.style.display = 'block';
    appContent.style.display = 'none';
    adminPanel.style.display = 'none';
    addFormSection.style.display = 'none';
    
    // Očisti formu
    document.getElementById('username').value = '';
    document.getElementById('password').value = '';
    document.getElementById('loginError').innerHTML = '';
}

// Refresh token mehanizam
async function refreshTokenFunc() {
    const storedRefreshToken = localStorage.getItem('refreshToken');
    if (!storedRefreshToken) return;
    
    try {
        const response = await fetch('/api/auth/refresh', {
            method: 'POST',
            headers: { 'Authorization': `Bearer ${storedRefreshToken}` }
        });
        
        if (response.ok) {
            const data = await response.json();
            token = data.token;
            refreshToken = data.refreshToken;
            localStorage.setItem('refreshToken', refreshToken);
            console.log('Token uspešno osvežen');
        } else {
            console.log('Refresh token istekao, molimo prijavite se ponovo');
            logout();
        }
    } catch (error) {
        console.log('Greška pri refresh tokenu');
    }
}

function startRefreshTimer() {
    // Refresh na svakih 50 minuta (malo pre isteka od 60 min)
    setInterval(refreshTokenFunc, 50 * 60 * 1000);
}

// Učitavanje igračaka
async function loadIgracke() {
    const tbody = document.getElementById('igrackeBody');
    tbody.innerHTML = '<tr><td colspan="7"><div class="loading">Učitavanje igračaka...</div></td></tr>';
    
    try {
        const response = await fetch('/api/igracke', {
            headers: { 'Authorization': `Bearer ${token}` }
        });
        
        if (response.ok) {
            const igracke = await response.json();
            
            if (igracke.length === 0) {
                tbody.innerHTML = '<tr><td colspan="7">📦 Nema igračaka u bazi. Dodajte prvu igračku!</td></tr>';
                return;
            }
            
            tbody.innerHTML = igracke.map(ig => `
                <tr>
                    <td>${ig.id}</td>
                    <td><strong>${ig.naziv}</strong></td>
                    <td>${ig.cena.toFixed(2)} RSD</td>
                    <td>${ig.kolicinaNaStanju} kom</td>
                    <td>${ig.opis || '-'}</td>
                    <td>${ig.kategorijaNaziv || 'Nema'}</td>
                    <td>
                        ${userRole === 'ADMIN' ? 
                            `<button class="btn-danger" style="padding:5px 12px" onclick="deleteIgracka(${ig.id})">🗑️ Obriši</button>` : 
                            '🔒 Samo admin'}
                    </td>
                </tr>
            `).join('');
        } else {
            tbody.innerHTML = '<tr><td colspan="7">❌ Greška pri učitavanju igračaka</td></tr>';
        }
    } catch (error) {
        tbody.innerHTML = '<tr><td colspan="7">❌ Greška pri povezivanju sa serverom</td></tr>';
    }
}

// Kreiranje igračke
window.createIgracka = async function() {
    const naziv = document.getElementById('naziv').value;
    const cena = parseFloat(document.getElementById('cena').value);
    const kolicinaNaStanju = parseInt(document.getElementById('kolicina').value);
    const opis = document.getElementById('opis').value;
    const kategorijaId = parseInt(document.getElementById('kategorijaId').value) || null;

    if (!naziv || isNaN(cena) || cena <= 0) {
        showAlert(addError, 'Naziv i cena su obavezni (cena > 0)', 'error');
        return;
    }

    try {
        const response = await fetch('/api/igracke', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${token}`
            },
            body: JSON.stringify({ naziv, cena, kolicinaNaStanju, opis, kategorijaId })
        });

        if (response.ok) {
            showAlert(addSuccess, '✅ Igračka uspešno dodata!', 'success');
            // Očisti formu
            document.getElementById('naziv').value = '';
            document.getElementById('cena').value = '';
            document.getElementById('kolicina').value = '';
            document.getElementById('opis').value = '';
            document.getElementById('kategorijaId').value = '';
            // Osveži listu
            loadIgracke();
            setTimeout(() => clearAlerts(), 3000);
        } else {
            const error = await response.text();
            showAlert(addError, 'Greška: ' + error, 'error');
        }
    } catch (error) {
        showAlert(addError, 'Greška pri povezivanju sa serverom', 'error');
    }
}

// Brisanje igračke
window.deleteIgracka = async function(id) {
    if (!confirm('Da li ste sigurni da želite da obrišete ovu igračku?')) return;
    
    try {
        const response = await fetch(`/api/igracke/${id}`, {
            method: 'DELETE',
            headers: { 'Authorization': `Bearer ${token}` }
        });
        
        if (response.ok) {
            showAlert(addSuccess, '✅ Igračka uspešno obrisana!', 'success');
            loadIgracke();
            setTimeout(() => clearAlerts(), 3000);
        } else {
            alert('Greška pri brisanju');
        }
    } catch (error) {
        alert('Greška pri povezivanju');
    }
}

// Helper funkcije
function showAlert(element, message, type) {
    element.innerHTML = `<div class="alert alert-${type === 'error' ? 'error' : 'success'}">${message}</div>`;
    setTimeout(() => {
        if (element.innerHTML.includes(message)) {
            element.innerHTML = '';
        }
    }, 5000);
}

function clearAlerts() {
    if (addError) addError.innerHTML = '';
    if (addSuccess) addSuccess.innerHTML = '';
}

// Proveri da li već postoji refresh token pri učitavanju stranice
document.addEventListener('DOMContentLoaded', () => {
    const storedRefresh = localStorage.getItem('refreshToken');
    if (storedRefresh) {
        // Pokušaj da obnovi sesiju
        refreshTokenFunc().then(() => {
            if (token) {
                showApp();
            }
        });
    }
});