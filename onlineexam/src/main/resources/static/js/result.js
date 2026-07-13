const resultId = new URLSearchParams(window.location.search).get("id");

fetch("/api/student/result/" + resultId)

.then(response => response.json())

.then(result => {

    document.getElementById("status").innerHTML =
        result.status;

    document.getElementById("totalQuestions").innerHTML =
        result.totalQuestions;

    document.getElementById("correctAnswers").innerHTML =
        result.correctAnswers;

    document.getElementById("wrongAnswers").innerHTML =
        result.wrongAnswers;

    document.getElementById("obtainedMarks").innerHTML =
        result.obtainedMarks;

    document.getElementById("totalMarks").innerHTML =
        result.totalMarks;

    document.getElementById("percentage").innerHTML =
        result.percentage.toFixed(2);

})

.catch(error=>{

    console.log(error);

});
function downloadPdf(){

    window.open(
        "/api/student/result/" + resultId + "/pdf",
        "_blank"
    );

}