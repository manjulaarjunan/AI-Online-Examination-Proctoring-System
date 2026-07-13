const params = new URLSearchParams(window.location.search);

const id = params.get("id");

fetch("/api/students/" + id)
.then(response => response.json())
.then(student => {

    document.getElementById("id").value = student.id;
    document.getElementById("name").value = student.name;
    document.getElementById("email").value = student.email;
    document.getElementById("password").value = student.password;
    document.getElementById("mobile").value = student.mobile;
    document.getElementById("department").value = student.department;

});

document.getElementById("editStudentForm")
.addEventListener("submit", function(e){

    e.preventDefault();

    fetch("/api/students/" + id, {

        method: "PUT",

        headers: {
            "Content-Type":"application/json"
        },

        body: JSON.stringify({

            name: document.getElementById("name").value,
            email: document.getElementById("email").value,
            password: document.getElementById("password").value,
            mobile: document.getElementById("mobile").value,
            department: document.getElementById("department").value

        })

    })

    .then(response => response.json())

    .then(data => {

        alert("Student Updated Successfully");

        window.location.href="/students";

    });

});