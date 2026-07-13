// Load Subjects

fetch("/api/subjects")

.then(response => response.json())

.then(data => {

    let options = "";

    data.forEach(subject => {

        options += `<option value="${subject.id}">
                        ${subject.subjectName}
                    </option>`;

    });

    document.getElementById("subject").innerHTML = options;

});

// Save Exam

document.getElementById("examForm")

.addEventListener("submit", function(e){

    e.preventDefault();

    fetch("/api/exams", {

        method:"POST",

        headers:{
            "Content-Type":"application/json"
        },

        body:JSON.stringify({

            examName:document.getElementById("examName").value,
            examCode:document.getElementById("examCode").value,
            duration:document.getElementById("duration").value,
            totalMarks:document.getElementById("totalMarks").value,
            examDate:document.getElementById("examDate").value,
            startTime:document.getElementById("startTime").value,
            endTime:document.getElementById("endTime").value,
            status:document.getElementById("status").value,

            subject:{
                id:document.getElementById("subject").value
            }

        })

    })

    .then(response => response.json())

    .then(data => {

        alert("Exam Added Successfully");

        window.location.href="/exams";

    });

});	// Load Subjects

	fetch("/api/subjects")

	.then(response => response.json())

	.then(data => {

	    let options = "";

	    data.forEach(subject => {

	        options += `<option value="${subject.id}">
	                        ${subject.subjectName}
	                    </option>`;

	    });

	    document.getElementById("subject").innerHTML = options;

	});

	// Save Exam

	document.getElementById("examForm")

	.addEventListener("submit", function(e){

	    e.preventDefault();

	    fetch("/api/exams", {

	        method:"POST",

	        headers:{
	            "Content-Type":"application/json"
	        },

	        body:JSON.stringify({

	            examName:document.getElementById("examName").value,
	            examCode:document.getElementById("examCode").value,
	            duration:document.getElementById("duration").value,
	            totalMarks:document.getElementById("totalMarks").value,
	            examDate:document.getElementById("examDate").value,
	            startTime:document.getElementById("startTime").value,
	            endTime:document.getElementById("endTime").value,
	            status:document.getElementById("status").value,

	            subject:{
	                id:document.getElementById("subject").value
	            }

	        })

	    })

	    .then(response => response.json())

	    .then(data => {

	        alert("Exam Added Successfully");

	        window.location.href="/exams";

	    });

	});