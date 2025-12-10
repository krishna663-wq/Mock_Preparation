async function convert() {
    let amt = document.getElementById("amount").value;
    let from = document.getElementById("from").value;
    let to = document.getElementById("to").value;

    let apiURL = `https://api.exchangerate-api.com/v4/latest/${from}`;

    let res = await fetch(apiURL);
    let data = await res.json();

    let rate = data.rates[to];
    let result = amt * rate;

    document.getElementById("output").innerHTML = result.toFixed(2);
}