loadExams();

function loadExams(){

fetch("/api/student/exams")

.then(response=>response.json())

.then(data=>{

let table="";

data.forEach(exam=>{

table += `

<tr>

<td>${exam.examName}</td>

<td>${exam.subject.subjectName}</td>

<td>${exam.examDate}</td>

<td>${exam.duration} Minutes</td>

<td>

<button
class="btn btn-success"
onclick="startExam(${exam.id})">

Start Exam

</button>

</td>

</tr>

`;

});

document.getElementById("examTable").innerHTML=table;

});

}

function startExam(id){

window.location.href="/start-exam?id="+id;

}