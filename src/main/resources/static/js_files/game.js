const name = localStorage.getItem('currentPlayer') || "Guest";
    document.getElementById('playerName').innerText = name;
    let tries = 0;
    const maxTries = 8;

    //Checking, what a user is writing
    async function enterGuess() {
        const input = document.querySelector('input[type="number"]');
        const val = input.value;
        if (val.length !== 4) return alert("Need 4 digits!");

        const res = await fetch(`http://localhost:8080/api/playerNumber?playerNumber=${val}&name=${name}`);
        const data = await res.json();
        
        tries++;
        document.querySelector('.tries-counter strong').innerText = tries;
        
        // Adding numbers in the history
        const list = document.querySelector('.history-list');
        list.innerHTML = `<li class="history-item"><span>${val}</span><span>${data.p}P, ${data.m}M</span></li>` + list.innerHTML;

        if (data.won || tries >= maxTries) {
            finishGame(data.won);
        }
        input.value = "";
    }

    async function finishGame(won) {
        document.querySelector('.input-section').style.display = 'none';
        const msg = document.querySelector('.result-message');
        msg.innerText = won ? "You Won!" : "You Lose!";
        msg.style.display = 'block';
        
        // Saving result in  Java
        await fetch(`http://localhost:8080/api/save?name=${name}&tries=${tries}&won=${won}`, {method: 'POST'});
        
        document.querySelector('.btn-action').style.display = 'block';
    }
    
    document.querySelector('.btn-enter').onclick = enterGuess;