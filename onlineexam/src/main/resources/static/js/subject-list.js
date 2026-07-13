loadSubjects();

function loadSubjects(){

fetch("/api/subjects")

.then(response=>response.json())

.then(data=>{

let table="";

data.forEach(subject=>{

table+=`

<tr>

<td>${subject.id}</td>

<td>${subject.subjectName}</td>

<td>${subject.subjectCode}</td>

<td>${subject.semester}</td>

<td>

<button
class="btn btn-warning btn-sm"
onclick="editSubject(${subject.id})">

Edit

</button>

<button
class="btn btn-danger btn-sm"
onclick="deleteSubject(${subject.id})">

Delete

</button>

</td>

</tr>

`;

});

document.getElementById("subjectTable").innerHTML=table;

});

}

function deleteSubject(id){

fetch("/api/subjects/"+id,{

method:"DELETE"

})

.then(response=>response.text())

.then(msg=>{

alert(msg);

loadSubjects();

});

}

function editSubject(id){

window.location.href="/edit-subject?id="+id;

}
document.getElementById("searchInput").addEventListener("keyup", function () {

    const keyword = this.value;

    fetch("/api/subjects/search?keyword=" + keyword)
        .then(response => response.json())
        .then(data => {

            let table = "";

            data.forEach(subject => {

                table += `
                <tr>
                    <td>${subject.id}</td>
                    <td>${subject.subjectName}</td>
                    <td>${subject.subjectCode}</td>
                    <td>${subject.semester}</td>
                    <td>
                        <button class="btn btn-warning btn-sm" onclick="editSubject(${subject.id})">Edit</button>
                        <button class="btn btn-danger btn-sm" onclick="deleteSubject(${subject.id})">Delete</button>
                    </td>
                </tr>`;
            });

            document.getElementById("subjectTable").innerHTML = table;
        });

});