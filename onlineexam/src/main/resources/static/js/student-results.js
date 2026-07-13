loadResults();


function loadResults() {


    fetch("/api/student/my-results", {


        method:"GET",


        credentials:"include"


    })


    .then(response => response.json())


    .then(data => {


        let rows = "";


        data.forEach(result => {


            rows += `

            <tr>

                <td>${result.examId}</td>

                <td>${result.obtainedMarks}</td>

                <td>${result.percentage.toFixed(2)}%</td>

                <td>${result.status}</td>

                <td>

                    <a
                    class="btn btn-success btn-sm"
                    href="/api/student/result/${result.id}/pdf"
                    target="_blank">

                    📄 Download PDF

                    </a>

                </td>

            </tr>

            `;


        });


        document.getElementById("resultTable")
        .innerHTML = rows;


    });


}