fetch("/api/students")
.then(response => response.json())
.then(data => {

    let table = "";

    data.forEach(student => {

        table += `
        <tr>

            <td>${student.id}</td>

            <td>${student.name}</td>

            <td>${student.email}</td>

            <td>${student.mobile}</td>

            <td>${student.department}</td>

            <td>

			<button class="btn btn-warning btn-sm"
			onclick="editStudent(${student.id})">

			Edit

			</button>

                <button class="btn btn-danger btn-sm"
                onclick="deleteStudent(${student.id})">

                    Delete

                </button>

            </td>

        </tr>
        `;

    });

    document.getElementById("studentTable").innerHTML = table;

});
function editStudent(id) {

    window.location.href = "/edit-student?id=" + id;

}

function deleteStudent(id){

    fetch("/api/students/"+id,{

        method:"DELETE"

    })

    .then(response=>response.text())

    .then(message=>{

        alert(message);

        location.reload();

    });

}
document.getElementById("searchInput")
.addEventListener("keyup", function(){

    const keyword = this.value;

    fetch("/api/students/search?keyword=" + keyword)

    .then(response => response.json())

    .then(data => {

        let table = "";

        data.forEach(student => {

            table += `
            <tr>

                <td>${student.id}</td>

                <td>${student.name}</td>

                <td>${student.email}</td>

                <td>${student.mobile}</td>

                <td>${student.department}</td>

                <td>

                    <button
                        class="btn btn-warning btn-sm"
                        onclick="editStudent(${student.id})">

                        Edit

                    </button>

                    <button
                        class="btn btn-danger btn-sm"
                        onclick="deleteStudent(${student.id})">

                        Delete

                    </button>

                </td>

            </tr>
            `;

        });

        document.getElementById("studentTable").innerHTML = table;

    });

});