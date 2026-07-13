const id = new URLSearchParams(window.location.search).get("id");

// Load Subjects
fetch("/api/subjects")
.then(response => response.json())
.then(subjects => {

    let options = "";

    subjects.forEach(subject => {
        options += `<option value="${subject.id}">
                        ${subject.subjectName}
                    </option>`;
    });

    document.getElementById("subject").innerHTML = options;

    // After loading subjects, load exam details
    loadExam();
});

// Load Exam Details
function loadExam() {

    fetch("/api/exams/" + id)
    .then(response => response.json())
    .then(exam => {

        document.getElementById("examName").value = exam.examName;
        document.getElementById("examCode").value = exam.examCode;
        document.getElementById("duration").value = exam.duration;
        document.getElementById("totalMarks").value = exam.totalMarks;
        document.getElementById("examDate").value = exam.examDate;
        document.getElementById("startTime").value = exam.startTime;
        document.getElementById("endTime").value = exam.endTime;
        document.getElementById("status").value = exam.status;
        document.getElementById("subject").value = exam.subject.id;

    });

}

// Update Exam
document.getElementById("examForm").addEventListener("submit", function(e){

    e.preventDefault();

    fetch("/api/exams/" + id, {

        method: "PUT",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify({

            examName: document.getElementById("examName").value,
            examCode: document.getElementById("examCode").value,
            duration: document.getElementById("duration").value,
            totalMarks: document.getElementById("totalMarks").value,
            examDate: document.getElementById("examDate").value,
            startTime: document.getElementById("startTime").value,
            endTime: document.getElementById("endTime").value,
            status: document.getElementById("status").value,

            subject: {
                id: document.getElementById("subject").value
            }

        })

    })
    .then(response => response.json())
    .then(data => {

        alert("Exam Updated Successfully");

        window.location.href = "/exams";

    });

});