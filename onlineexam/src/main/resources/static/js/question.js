// Load Subjects

fetch("/api/subjects")

.then(response=>response.json())

.then(data=>{

let options="";

data.forEach(subject=>{

options += `<option value="${subject.id}">${subject.subjectName}</option>`;

});

document.getElementById("subject").innerHTML=options;

});

// Save Question

document.getElementById("questionForm")

.addEventListener("submit",function(e){

e.preventDefault();

fetch("/api/questions",{

method:"POST",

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

.then(response=>response.json())

.then(data=>{

alert("Question Added Successfully");

window.location.href="/questions";

});

});