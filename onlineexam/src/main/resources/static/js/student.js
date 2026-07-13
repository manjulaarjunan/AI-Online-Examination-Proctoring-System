document.getElementById("studentForm").addEventListener("submit", function(e){

    e.preventDefault();

    fetch("/api/students",{

        method:"POST",

        headers:{
            "Content-Type":"application/json"
        },

        body:JSON.stringify({

            name:document.getElementById("name").value,
            email:document.getElementById("email").value,
            password:document.getElementById("password").value,
            mobile:document.getElementById("mobile").value,
            department:document.getElementById("department").value

        })

    })

    .then(response=>response.json())

    .then(data=>{

        alert("Student Added Successfully");

        window.location.href="/students";

    });

});