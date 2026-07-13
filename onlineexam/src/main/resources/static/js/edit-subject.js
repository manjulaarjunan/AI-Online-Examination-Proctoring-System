const params = new URLSearchParams(window.location.search);

const id = params.get("id");

// Load subject details
fetch("/api/subjects/" + id)
.then(response => response.json())
.then(subject => {

    document.getElementById("subjectName").value = subject.subjectName;
    document.getElementById("subjectCode").value = subject.subjectCode;
    document.getElementById("semester").value = subject.semester;

});

// Update subject
document.getElementById("subjectForm")
.addEventListener("submit", function(e) {

    e.preventDefault();

    fetch("/api/subjects/" + id, {

        method: "PUT",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify({

            subjectName: document.getElementById("subjectName").value,
            subjectCode: document.getElementById("subjectCode").value,
            semester: document.getElementById("semester").value

        })

    })

    .then(response => response.json())

    .then(data => {

        alert("Subject Updated Successfully");

        window.location.href = "/subjects";

    })

    .catch(error => console.error(error));

});