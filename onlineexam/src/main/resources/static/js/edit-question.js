const id = new URLSearchParams(window.location.search).get("id");

// Load subjects
fetch("/api/subjects")
.then(res => res.json())
.then(subjects => {

    let options = "";

    subjects.forEach(subject => {

        options += `<option value="${subject.id}">${subject.subjectName}</option>`;

    });

    document.getElementById("subject").innerHTML = options;

    loadQuestion();
});

function loadQuestion(){

    fetch("/api/questions/" + id)

    .then(res => res.json())

    .then(question => {

        document.getElementById("question").value = question.question;
        document.getElementById("optionA").value = question.optionA;
        document.getElementById("optionB").value = question.optionB;
        document.getElementById("optionC").value = question.optionC;
        document.getElementById("optionD").value = question.optionD;
        document.getElementById("correctAnswer").value = question.correctAnswer;
        document.getElementById("marks").value = question.marks;
        document.getElementById("difficulty").value = question.difficulty;
        document.getElementById("subject").value = question.subject.id;

    });

}

document.getElementById("questionForm")

.addEventListener("submit", function(e){

    e.preventDefault();

    fetch("/api/questions/" + id,{

        method:"PUT",

        headers:{
            "Content-Type":"application/json"
        },

        body:JSON.stringify({

            question:document.getElementById("question").value,
            optionA:document.getElementById("optionA").value,
            optionB:document.getElementById("optionB").value,
            optionC:document.getElementById("optionC").value,
            optionD:document.getElementById("optionD").value,
            correctAnswer:document.getElementById("correctAnswer").value,
            marks:document.getElementById("marks").value,
            difficulty:document.getElementById("difficulty").value,
            subject:{
                id:document.getElementById("subject").value
            }

        })

    })

    .then(res => res.json())

    .then(data => {

        alert("Question Updated Successfully");

        window.location.href="/questions";

    });

});