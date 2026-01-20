function saveNameAndStart() {
    const name = document.getElementById('playerName').value;
    if (!name) return alert("Enter name!");
    localStorage.setItem('currentPlayer', name);
    location.href = 'game.html';
}