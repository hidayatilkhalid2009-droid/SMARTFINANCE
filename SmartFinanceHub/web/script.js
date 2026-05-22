let balance = 0;
let history = [];

function addMoney() {
    let amount = parseInt(document.getElementById("amount").value);

    if (amount > 0) { // PERCABANGAN
        balance += amount;
        history.push("Pemasukan: Rp " + amount); // ARRAY
        updateUI();
    }
}

function reduceMoney() {
    let amount = parseInt(document.getElementById("amount").value);

    if (amount <= balance) { // PERCABANGAN
        balance -= amount; // PENGURANGAN
        history.push("Pengeluaran: Rp " + amount);
        updateUI();
    } else {
        alert("Saldo tidak cukup!");
    }
}

function updateUI() { // METHOD
    document.getElementById("balance").innerText = balance;
    let list = document.getElementById("history");
    list.innerHTML = "";

    for (let i = 0; i < history.length; i++) {
        list.innerHTML += `<li>${history[i]}</li>`;
    }
}