let form = document.querySelector("form");

let nameInput = document.getElementById("name");
let emailInput = document.getElementById("email");
let phoneInput = document.getElementById("phone");
let passwordInput = document.getElementById("password");

let msgs = document.querySelectorAll(".msg");

form.addEventListener("submit", (e) => {

    let nameval = nameInput.value.trim();
    let emailval = emailInput.value.trim();
    let phoneval = phoneInput.value.trim();
    let passval = passwordInput.value.trim();

    msgs.forEach(m => m.innerText = "");

    let namereq = /^[A-Za-z ]{3,}$/;
    let emailreq = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    let phonereq = /^[0-9]{10}$/;
    let passreq = /^.{6,}$/;

    let valid = true;

    if (!namereq.test(nameval)) {
        msgs[0].innerText = "Enter valid name";
        msgs[0].style.color = "red";
        valid = false;
    }

    if (!emailreq.test(emailval)) {
        msgs[1].innerText = "Enter valid email";
        msgs[1].style.color = "red";
        valid = false;
    }

    if (!phonereq.test(phoneval)) {
        msgs[2].innerText = "Enter valid phone number";
        msgs[2].style.color = "red";
        valid = false;
    }

    if (!passreq.test(passval)) {
        msgs[3].innerText = "Password must be at least 6 characters";
        msgs[3].style.color = "red";
        valid = false;
    }

    if (!valid) {
        e.preventDefault();
    }
});
