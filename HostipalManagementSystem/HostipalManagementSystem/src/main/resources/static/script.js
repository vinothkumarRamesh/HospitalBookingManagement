const BASE_URL = "http://localhost:8080";

// Add Patient
function addPatient() {
    fetch(`${BASE_URL}/patient/addpatient`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            name: document.getElementById("pname").value,
            age: document.getElementById("page").value
        })
    }).then(() => alert("Patient Added"));
}

// Add Doctor
function addDoctor() {
    fetch(`${BASE_URL}/doctor/add`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            name: document.getElementById("dname").value,
            Specialization: document.getElementById("specialization").value
        })
    }).then(() => alert("Doctor Added"));
}

// Book Appointment
function bookAppointment() {
    const patientId = document.getElementById("patientId").value;
    const doctorId = document.getElementById("doctorId").value;

    fetch(`${BASE_URL}/appointment/book?patientId=${patientId}&doctorId=${doctorId}`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            appointmentDate: document.getElementById("date").value
        })
    }).then(() => alert("Appointment Booked"));
}

// Get Data
// Get Patients
function getPatients() {
    fetch(`${BASE_URL}/patient/getpatient`)
    .then(res => res.json())
    .then(data => {
        let html = `
        <h2>Patients List</h2>
        <table border="1">
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Age</th>
            </tr>`;

        data.forEach(p => {
            html += `
            <tr>
                <td>${p.id}</td>
                <td>${p.name}</td>
                <td>${p.age}</td>
            </tr>`;
        });

        html += `</table>`;
        document.getElementById("output").innerHTML = html;
    });
}

// Get Doctors
function getDoctors() {
    fetch(`${BASE_URL}/doctor/get`)
    .then(res => res.json())
    .then(data => {
        let html = `
        <h2>Doctors List</h2>
        <table border="1">
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Specialization</th>
            </tr>`;

        data.forEach(d => {
            html += `
            <tr>
                <td>${d.id}</td>
                <td>${d.name}</td>
                <td>${d.Specialization}</td>
            </tr>`;
        });

        html += `</table>`;
        document.getElementById("output").innerHTML = html;
    });
}

// Get Appointments
function getAppointments() {
    fetch(`${BASE_URL}/appointment/get`)
    .then(res => res.json())
    .then(data => {
        let html = `
        <h2>Appointments</h2>
        <table border="1">
            <tr>
                <th>ID</th>
                <th>Patient ID</th>
                <th>Doctor ID</th>
                <th>Date</th>
            </tr>`;

        data.forEach(a => {
            html += `
            <tr>
                <td>${a.id}</td>
                <td>${a.patient?.id || a.patientId}</td>
                <td>${a.doctor?.id || a.doctorId}</td>
                <td>${a.appointmentDate}</td>
            </tr>`;
        });

        html += `</table>`;
        document.getElementById("output").innerHTML = html;
    });
}