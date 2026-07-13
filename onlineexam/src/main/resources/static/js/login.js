document.getElementById("loginForm").addEventListener("submit", function(event) {

    event.preventDefault();

    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;

    fetch("/api/admin/login", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            username: username,
            password: password
        })
    })
    .then(response => response.json())
    .then(data => {

        if (data.success) {
            alert("Login Successful");
            window.location.href = "/dashboard";
        } else {
            alert("Invalid Username or Password");
        }

    })
    .catch(error => {
        console.error(error);
    });

});