loadExams();

function loadExams(){

fetch("/api/exams")

.then(response=>response.json())

.then(data=>{

let table="";

data.forEach(exam=>{

table += `

<tr>

<td>${exam.id}</td>

<td>${exam.examName}</td>

<td>${exam.examCode}</td>

<td>${exam.subject.subjectName}</td>

<td>${exam.examDate}</td>

<td>${exam.status}</td>

<td>

<button class="btn btn-warning btn-sm"
onclick="editExam(${exam.id})">
Edit
</button>

<button class="btn btn-danger btn-sm"
onclick="deleteExam(${exam.id})">
Delete
</button>

</td>

</tr>

`;

});

document.getElementById("examTable").innerHTML=table;

});

}
function deleteExam(id){

if(confirm("Delete this exam?")){

fetch("/api/exams/"+id,{

method:"DELETE"

})

.then(response=>response.text())

.then(message=>{

alert(message);

loadExams();

});

}

}
document.getElementById("searchInput")

.addEventListener("keyup",function(){

const keyword=this.value;

fetch("/api/exams/search?keyword="+keyword)

.then(response=>response.json())

.then(data=>{

let table="";

data.forEach(exam=>{

table +=`

<tr>

<td>${exam.id}</td>

<td>${exam.examName}</td>

<td>${exam.examCode}</td>

<td>${exam.subject.subjectName}</td>

<td>${exam.examDate}</td>

<td>${exam.status}</td>

<td>

<button class="btn btn-warning btn-sm"
onclick="editExam(${exam.id})">
Edit
</button>

Edit

</button>

<button class="btn btn-danger btn-sm"
onclick="deleteExam(${exam.id})">

Delete

</button>
<button
class="btn btn-info"
onclick="assignQuestions(${exam.id})">

Assign Questions

</button>

</td>

</tr>

`;

});

document.getElementById("examTable").innerHTML=table;

});

});
function editExam(id) {

    alert("Edit Clicked: " + id);

    window.location.href = "/edit-exam?id=" + id;
}
function assignQuestions(id){

    window.location.href="/assign-questions?id="+id;

}