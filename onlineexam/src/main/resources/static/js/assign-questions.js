const examId = new URLSearchParams(window.location.search).get("id");

document.getElementById("examId").value = examId;

loadQuestions();

function loadQuestions(){

fetch("/api/exams/questions")

.then(response=>response.json())

.then(data=>{

let html="";

data.forEach(q=>{

html+=`

<div class="form-check">

<input
class="form-check-input"
type="checkbox"
value="${q.id}">

<label class="form-check-label">

${q.question}

</label>

</div>

`;

});

document.getElementById("questionList").innerHTML=html;

});

}

function saveQuestions(){

let ids=[];

document.querySelectorAll("input[type=checkbox]:checked")

.forEach(c=>{

ids.push(parseInt(c.value));

});

fetch("/api/exams/"+examId+"/assign",{

method:"POST",

headers:{

"Content-Type":"application/json"

},

body:JSON.stringify(ids)

})

.then(response=>response.text())

.then(msg=>{

alert(msg);

window.location.href="/exams";

});

}