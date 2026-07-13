loadResults();

function loadResults(){

fetch("/api/results")

.then(response=>response.json())

.then(data=>{

displayResults(data);

});

}

function displayResults(results){

let rows="";

results.forEach(result=>{

rows+=`

<tr>

<td>${result.id}</td>

<td>${result.studentId}</td>

<td>${result.examId}</td>

<td>${result.correctAnswers}</td>

<td>${result.wrongAnswers}</td>

<td>${result.obtainedMarks}</td>

<td>${result.percentage.toFixed(2)}%</td>

<td>${result.status}</td>

</tr>

`;

});

document.getElementById("resultTable").innerHTML=rows;

}

function searchResult(){

let studentId=document.getElementById("studentSearch").value;

let examId=document.getElementById("examSearch").value;

if(studentId!=""){

fetch("/api/results/student/"+studentId)

.then(response=>response.json())

.then(data=>{

displayResults(data);

});

}

else if(examId!=""){

fetch("/api/results/exam/"+examId)

.then(response=>response.json())

.then(data=>{

displayResults(data);

});

}

else{

loadResults();

}

}