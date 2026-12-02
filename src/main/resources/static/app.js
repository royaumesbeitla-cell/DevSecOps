// Web page logic: talks to the REST API in ProductController.java
const API = "/api/products";
const LOW_STOCK = 5;

const form = document.getElementById("product-form");
const error = document.getElementById("error");
const body = document.getElementById("products");

// Load all products and draw the table
async function load() {
    const response = await fetch(API);
    const products = await response.json();
    draw(products);
}

function draw(products) {
    body.replaceChildren();
    let items = 0;
    let value = 0;
    let low = 0;

    for (const p of products) {
        items += p.quantity;
        value += p.price * p.quantity;
        if (p.quantity < LOW_STOCK) low++;

        const row = document.createElement("tr");
        if (p.quantity < LOW_STOCK) row.className = "low";

        // textContent (never innerHTML): a product name like <script> is shown as text, not run (no XSS)
        row.append(
            cell(p.name),
            cell(p.price.toFixed(2)),
            stockCell(p),
            cell((p.price * p.quantity).toFixed(2)),
            deleteCell(p)
        );
        body.append(row);
    }

    document.getElementById("stat-products").textContent = products.length;
    document.getElementById("stat-items").textContent = items;
    document.getElementById("stat-value").textContent = value.toFixed(2);
    document.getElementById("stat-low").textContent = low;
    document.getElementById("empty").hidden = products.length > 0;
}

function cell(text) {
    const td = document.createElement("td");
    td.textContent = text;
    return td;
}

// Stock column with - and + buttons
function stockCell(p) {
    const td = document.createElement("td");
    td.className = "stock";
    const count = document.createElement("span");
    count.textContent = p.quantity;
    td.append(
        button("-", "small", () => changeStock(p, -1)),
        count,
        button("+", "small", () => changeStock(p, 1))
    );
    return td;
}

function deleteCell(p) {
    const td = document.createElement("td");
    td.append(button("Delete", "delete", () => remove(p)));
    return td;
}

function button(label, className, onClick) {
    const b = document.createElement("button");
    b.type = "button";
    b.textContent = label;
    b.className = className;
    b.addEventListener("click", onClick);
    return b;
}

async function send(method, url, data) {
    const response = await fetch(url, {
        method: method,
        headers: { "Content-Type": "application/json" },
        body: data ? JSON.stringify(data) : undefined
    });
    error.textContent = response.ok ? "" : "The server refused this request (check the values).";
    await load();
}

function changeStock(p, delta) {
    if (p.quantity + delta < 0) return;
    send("PUT", API + "/" + p.id, { name: p.name, price: p.price, quantity: p.quantity + delta });
}

function remove(p) {
    send("DELETE", API + "/" + p.id);
}

form.addEventListener("submit", (event) => {
    event.preventDefault();
    send("POST", API, {
        name: document.getElementById("name").value,
        price: Number(document.getElementById("price").value),
        quantity: Number(document.getElementById("quantity").value)
    });
    form.reset();
});

load();
