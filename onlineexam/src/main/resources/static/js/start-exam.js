// ======================================
// Start Exam JavaScript
// ======================================

// Get Exam ID from URL
const examId = new URLSearchParams(window.location.search).get("id");

// Variables
let questions = [];
let currentQuestion = 0;
let answers = {};
let warningCount = 0;
let examSubmitted = false;
let malpractice = false;
// ======================================
// Load Questions
// ======================================

fetch("/api/student/exams/" + examId + "/questions")

.then(response => response.json())

.then(data => {

    questions = data;

    console.log("Questions :", questions);

    if (questions.length > 0) {

        showQuestion();

    } else {

        alert("No questions found for this exam.");

    }

})

.catch(error => {

    console.log(error);

});

// ======================================
// Show Question
// ======================================

function showQuestion() {

    const q = questions[currentQuestion];

    document.getElementById("questionNo").innerHTML =
        "Question " + (currentQuestion + 1) + " of " + questions.length;

    document.getElementById("questionText").innerHTML =
        q.question;

    document.getElementById("optionA").innerHTML =
        q.optionA;

    document.getElementById("optionB").innerHTML =
        q.optionB;

    document.getElementById("optionC").innerHTML =
        q.optionC;

    document.getElementById("optionD").innerHTML =
        q.optionD;

    // Remove old selection
    document.querySelectorAll("input[name='answer']").forEach(radio => {

        radio.checked = false;

    });

    // Restore saved answer
    if (answers[q.id]) {

        document.querySelector(
            "input[name='answer'][value='" + answers[q.id] + "']"
        ).checked = true;

    }

}

// ======================================
// Save Answer
// ======================================

function saveAnswer() {

    let selected = document.querySelector(
        "input[name='answer']:checked"
    );

    if (selected) {

        answers[questions[currentQuestion].id] = selected.value;

    }

}

// ======================================
// Next Question
// ======================================

function nextQuestion() {

    saveAnswer();

    if (currentQuestion < questions.length - 1) {

        currentQuestion++;

        showQuestion();

    } else {

        alert("This is the last question.");

    }

}

// ======================================
// Previous Question
// ======================================

function previousQuestion() {

    saveAnswer();

    if (currentQuestion > 0) {

        currentQuestion--;

        showQuestion();

    } else {

        alert("This is the first question.");

    }

}

// ======================================
// Timer
// ======================================

let seconds = 3600;

let timer = setInterval(function () {

    seconds--;

    let minutes = Math.floor(seconds / 60);

    let sec = seconds % 60;

    document.getElementById("timer").innerHTML =
        minutes + ":" + (sec < 10 ? "0" + sec : sec);

    if (seconds <= 0) {

        clearInterval(timer);

        alert("Time Over!");

        submitExam();

    }

}, 1000);

// ======================================
// Submit Exam
// ======================================
// ======================================
// Submit Exam
// ======================================

function submitExam() {


    if(examSubmitted){

        return;

    }


    examSubmitted = true;


    saveAnswer();


    console.log("Answers :", answers);


	fetch("/api/student/submit/" + examId, {

	method:"POST",

	credentials:"include",

	headers:{

	"Content-Type":"application/json"

	},

	body:JSON.stringify(answers)

	})


    


    .then(response => {


        if (!response.ok) {


            throw new Error("Submission Failed");


        }


        return response.json();


    })


    .then(result => {


        alert("Exam Submitted Successfully");


        window.location.href =
        "/result?id=" + result.id;


    })


    .catch(error => {


        console.log(error);


        alert("Failed to submit exam.");


    });


}
document.addEventListener(
"visibilitychange",
function(){


    if(document.hidden){


        alert(
        "Warning! Tab switching detected"
        );


        addWarning(
        "TAB SWITCH DETECTED"
        );


    }


});
function saveProctorLog(activity){


fetch("/api/proctor/log",{


method:"POST",


headers:{

"Content-Type":"application/json"

},


body:JSON.stringify({


studentId:1,


examId:examId,


activity:activity


})


})


.then(response=>response.json())


.then(data=>{


console.log(
"Proctor log saved",
data
);


});


}
let video =
document.getElementById("webcam");


navigator.mediaDevices
.getUserMedia({
    video:true
})

.then(stream=>{

    video.srcObject = stream;

    document.getElementById("cameraStatus")
    .innerHTML =
    "Camera Active";

})

.catch(error=>{


    document.getElementById("cameraStatus")
    .innerHTML =
    "Camera Blocked";


    saveProctorLog(
    "CAMERA BLOCKED"
    );


});
// Load Face Detection AI Model

Promise.all([

faceapi.nets.tinyFaceDetector
.loadFromUri("/models"),

faceapi.nets.faceLandmark68Net
.loadFromUri("/models")

])
.then(()=>{

    console.log("✅ AI MODEL LOADED");

    startFaceDetection();

})
.catch(error=>{

    console.log("MODEL ERROR", error);

});
function startFaceDetection(){


console.log("Face Detection Started");


setInterval(async()=>{


const detections =
await faceapi
.detectAllFaces(
video,
new faceapi.TinyFaceDetectorOptions()
)
.withFaceLandmarks();


console.log(
"Face Count = ",
detections.length
);


// NO FACE

if(detections.length == 0){


document.getElementById("cameraStatus")
.innerHTML =
"<span style='color:red'>❌ FACE NOT DETECTED</span>";


addWarning(
"FACE NOT DETECTED"
);


}


// MULTIPLE FACE

else if(detections.length > 1){


document.getElementById("cameraStatus")
.innerHTML =
"<span style='color:orange'>⚠ MULTIPLE FACES DETECTED</span>";


addWarning(
"MULTIPLE FACES DETECTED"
);


}


// ONE FACE + EYE CHECK

else{


document.getElementById("cameraStatus")
.innerHTML =
"<span style='color:green'>✅ FACE VERIFIED</span>";



let landmarks =
detections[0].landmarks;


let leftEye =
landmarks.getLeftEye();


let rightEye =
landmarks.getRightEye();


let eyeGap =
rightEye[0].x -
leftEye[3].x;


console.log(
"Eye Gap = ",
eyeGap
);



if(eyeGap < 20){


document.getElementById("cameraStatus")
.innerHTML =
"<span style='color:red'>👀 EYE MOVEMENT DETECTED</span>";


addWarning(
"EYE MOVEMENT DETECTED"
);


}


}



},3000);


}
function addWarning(activity){


    if(examSubmitted){

        return;

    }


    warningCount++;


    document.getElementById("warningBox")
    .innerHTML =
    "Warnings : " + warningCount + " / 3";


    saveProctorLog(activity);


    alert(
        "Warning " +
        warningCount +
        "/3 : " +
        activity
    );


	if(warningCount >= 3){


	    malpractice = true;


	    alert(
	    "Exam terminated due to malpractice"
	    );


	    submitExam();


	}


}
if(detections.length == 1){


let landmarks =
detections[0].landmarks;


let leftEye =
landmarks.getLeftEye();


let rightEye =
landmarks.getRightEye();


let leftX =
leftEye[0].x;


let rightX =
rightEye[3].x;


let eyeDistance =
rightX - leftX;


if(eyeDistance < 40){


addWarning(
"EYE MOVEMENT DETECTED"
);


document.getElementById("cameraStatus")
.innerHTML =
"👀 Suspicious Eye Movement";


}


}