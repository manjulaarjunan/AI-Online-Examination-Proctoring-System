document.getElementById("welcomeMessage").innerHTML =
"Welcome Student";

// Later we'll load real data from the backend
fetch("/api/student/exams")

.then(response=>response.json())

.then(data=>{


document.getElementById("examCount")
.innerHTML=data.length;


});
document.getElementById("completedCount").innerHTML = 0;
document.getElementById("resultCount").innerHTML = 0;
// Completed Exams

fetch("/api/student/completed-count")

.then(response => response.json())

.then(count => {

    document.getElementById("completedCount").innerHTML = count;

});

// Results

fetch("/api/student/result-count")

.then(response => response.json())

.then(count => {

    document.getElementById("resultCount").innerHTML = count;

});