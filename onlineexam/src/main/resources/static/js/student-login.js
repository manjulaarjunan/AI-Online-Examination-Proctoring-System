document.getElementById("loginForm")
.addEventListener("submit", function(e){


    e.preventDefault();


    fetch("/api/student/login",{


        method:"POST",


        credentials:"include",


        headers:{

            "Content-Type":"application/json"

        },


        body:JSON.stringify({


            email:
            document.getElementById("email").value,


            password:
            document.getElementById("password").value


        })


    })


    .then(response=>response.json())


    .then(data=>{


        if(data.success){


            window.location.href =
            "/student-dashboard";


        }
        else{


            document.getElementById("message")
            .innerHTML =
            "Invalid Email or Password";


        }


    });


});