loadQuestions();

function loadQuestions(){

fetch("/api/questions")

.then(response=>response.json())

.then(data=>{

let table="";

data.forEach(question=>{

table += `

<tr>

<td>${question.id}</td>

<td>${question.subject.subjectName}</td>

<td>${question.question}</td>

<td>${question.marks}</td>

<td>${question.difficulty}</td>

<td>

<button class="btn btn-warning btn-sm"
onclick="editQuestion(${question.id})">
Edit
</button>

<button class="btn btn-danger btn-sm"
onclick="deleteQuestion(${question.id})">
Delete
</button>

</td>

</tr>

`;

});

document.getElementById("questionTable").innerHTML = table;

});

}
function editQuestion(id){

    window.location.href="/edit-question?id="+id;

}
function deleteQuestion(id){

    if(confirm("Are you sure you want to delete this question?")){

        fetch("/api/questions/" + id,{

            method:"DELETE"

        })

        .then(response=>response.text())

        .then(message=>{

            alert(message);

            loadQuestions();

        });

    }

}
document.getElementById("searchInput")
.addEventListener("keyup",function(){

    const keyword=this.value;

    fetch("/api/questions/search?keyword="+keyword)

    .then(response=>response.json())

    .then(data=>{

        let table="";

        data.forEach(question=>{

            table+=`

            <tr>

            <td>${question.id}</td>

            <td>${question.subject.subjectName}</td>

            <td>${question.question}</td>

            <td>${question.marks}</td>

            <td>${question.difficulty}</td>

            <td>

            <button class="btn btn-warning btn-sm"
            onclick="editQuestion(${question.id})">
            Edit
            </button>

            <button class="btn btn-danger btn-sm"
            onclick="deleteQuestion(${question.id})">
            Delete
            </button>

            </td>

            </tr>

            `;

        });

        document.getElementById("questionTable").innerHTML=table;

    });

});