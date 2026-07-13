document.addEventListener("DOMContentLoaded", function () {


fetch("/api/dashboard")

.then(response => response.json())

.then(data => {


    // Dashboard Cards

    document.getElementById("studentCount").innerHTML =
    data.totalStudents;


    document.getElementById("subjectCount").innerHTML =
    data.totalSubjects;


    document.getElementById("questionCount").innerHTML =
    data.totalQuestions;


    document.getElementById("examCount").innerHTML =
    data.totalExams;


    document.getElementById("resultCount").innerHTML =
    data.resultCount;


    document.getElementById("passCount").innerHTML =
    data.passCount;


    document.getElementById("failCount").innerHTML =
    data.failCount;


    document.getElementById("averageScore").innerHTML =
    data.averageScore.toFixed(2)+"%";



    // PASS FAIL PIE CHART

    new Chart(
    document.getElementById("resultChart"),
    {

    type:"pie",

    data:{

        labels:[
        "PASS",
        "FAIL"
        ],


        datasets:[{

        data:[

            data.passCount,

            data.failCount

        ]

        }]

    }


    });



    // SYSTEM OVERVIEW BAR CHART


    new Chart(
    document.getElementById("overviewChart"),
    {


    type:"bar",


    data:{


        labels:[

        "Students",

        "Subjects",

        "Questions",

        "Exams",

        "Results"

        ],


        datasets:[{


        label:"System Data",


        data:[


            data.totalStudents,


            data.totalSubjects,


            data.totalQuestions,


            data.totalExams,


            data.resultCount


        ],


        borderWidth:1


        }]


    },


    options:{


        responsive:true,


        scales:{


            y:{


                beginAtZero:true


            }


        }


    }


    });



})


.catch(error=>{

console.log(error);

});


});