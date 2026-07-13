document.getElementById("subjectForm")
.addEventListener("submit", function(e){

    e.preventDefault();

    fetch("/api/subjects",{

        method:"POST",

        headers:{
            "Content-Type":"application/json"
        },

        body:JSON.stringify({

            subjectName:document.getElementById("subjectName").value,
            subjectCode:document.getElementById("subjectCode").value,
            semester:document.getElementById("semester").value

        })

    })

    .then(response=>response.json())

    .then(data=>{

        alert("Subject Added Successfully");

        window.location.href="/subjects";

    });

});