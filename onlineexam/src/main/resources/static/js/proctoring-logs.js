fetch("/api/proctor/logs")

.then(response => response.json())

.then(data => {


let table =
document.getElementById("logTable");


data.forEach(log => {


table.innerHTML +=

`
<tr>

<td>${log.id}</td>

<td>${log.studentId}</td>

<td>${log.examId}</td>

<td>${log.activity}</td>

<td>${log.time}</td>

</tr>

`;


});


})

.catch(error => console.log(error));