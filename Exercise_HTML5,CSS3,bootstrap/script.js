console.log("Welcome to the Community Portal");
window.onload = () => alert("Page fully loaded!");

const eventName = "Music Fest";
const eventDate = "2026-06-15";
let seats = 50;

console.log(`${eventName} on ${eventDate}, Seats: ${seats}`);
seats--;



const events = [
    { name: "Music Fest", date: "2026-06-15", seats: 50 },
    { name: "Food Fair", date: "2026-05-01", seats: 0 },
];

events.forEach((ev) => {
    if (new Date(ev.date) > new Date() && ev.seats > 0) {
    console.log(ev.name);
    }
});

function register(ev) {
    try {
        if (ev.seats <= 0) throw new Error("No seats left");
        ev.seats--;
    } catch (err) {
    console.error(err.message);
    }
}


function addEvent(name, date, seats) {
    return { name, date, seats };
}

function registerUser(event) {
    event.seats--;
}

function filterEventsByCategory(events, category, callback) {
    return events.filter((ev) => ev.category === category).map(callback);
}

function categoryCounter() {
    let count = 0;
    return () => ++count;
}
const musicCounter = categoryCounter();

class Event {
    constructor(name, date, seats) {
    this.name = name;
    this.date = date;
    this.seats = seats;
    }
}
Event.prototype.checkAvailability = function () {
    return this.seats > 0;
};

const ev = new Event("Dance Show", "2026-07-01", 20);
console.log(Object.entries(ev));

let eventsList = [];
eventsList.push(new Event("Workshop", "2026-06-20", 30));

const musicEvents = eventsList.filter((ev) => ev.name.includes("Music"));
const cards = eventsList.map((ev) => `Event: ${ev.name}`);

//dom manipulation
const container = document.querySelector("#events");
eventsList.forEach((ev) => {
    const card = document.createElement("div");
    card.textContent = `${ev.name} - ${ev.date}`;
    container.appendChild(card);
});


document.querySelector("#registerBtn").onclick = () => registerUser(ev);
document.querySelector("#categoryFilter").onchange = (e) =>
    filterEventsByCategory(eventsList, e.target.value, (ev) => ev.name);
document.querySelector("#searchBox").onkeydown = (e) =>
    console.log("Searching:", e.key);


fetch("events.json")
    .then((res) => res.json())
    .then((data) => console.log(data))
    .catch((err) => console.error(err));

async function loadEvents() {
    try {
        const res = await fetch("events.json");
        const data = await res.json();
        console.log(data);
    } catch (err) {
    console.error(err);
    }
}

function greet(name = "Guest") {
    console.log(`Hello ${name}`);
}

const { name, date } = ev; 
const cloned = [...eventsList]; 

//forms 
document.querySelector("form").onsubmit = (e) => {
    e.preventDefault();
    const { name, email, eventType } = e.target.elements;
    if (!name.value || !email.value) {
        alert("Fill all fields!");
    }
};

fetch("https://mockapi.com/register", {
    method: "POST",
    body: JSON.stringify({ name: "Jahnavi", email: "test@test.com" }),
})
.then((res) => res.json())
.then((data) => alert("Registered!"))
.catch((err) => alert("Failed"));

$("#registerBtn").click(() => alert("Registered!"));
$(".eventCard").fadeIn().fadeOut();
