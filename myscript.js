function showCourses() {
    fetch("http://localhost:8080/Courses")
        .then((response) => response.json())
        .then((courses) => {
            const datatable = document.getElementById("coursetable")

            courses.forEach(course => {
                var row = `
            <tr>
                <td>${course.courseid}</td>
                <td>${course.courseName}</td>
                <td>${course.durationInWeeks}</td>
                <td>${course.trainer}</td>
            </tr>
            `;
                datatable.innerHTML += row;

            });
        });
}
function  showEnrolledStudents() {
    fetch("http://localhost:8080/Courses/Enrolled")
        .then((response) => response.json())
        .then((Students) => {
            const datatable = document.getElementById("enrolltable")

            Students.forEach(Student => {
                var row = `
            <tr>
                <td>${Student.name}</td>
                <td>${Student.emailId}</td>
                <td>${Student.courseName}</td>
               
            </tr>
            `;
                datatable.innerHTML += row;

            });
        });
}