async function loadLeaders() {
        const res = await fetch('http://localhost:8080/api/leaderboard');
        const data = await res.json();
        const tbody = document.querySelector('tbody');
        tbody.innerHTML = data.map((p, i) => `
            <tr>
                <td class="rank">${i+1}</td>
                <td>${p.name}</td>
                <td>${p.avgTries}</td>
                <td>${p.wins}</td>
            </tr>
        `).join('');
    }
    loadLeaders();