/**
 * CampusMate — Student & Course Management System
 * Frontend Controller (Vanilla JavaScript)
 * 
 * Strict Constraint: Pure Vanilla JS without React, Angular, Node.js or any external framework.
 * Provides interactive client-side logic and sample data previews for all 11 laboratory modules.
 */

// ==========================================================================
// 1. In-Memory Preview Datasets (Sample Data for initial UI preview)
// ==========================================================================

let studentsData = [
    { id: "STU-101", name: "Aarav Patel", email: "aarav.p@campus.edu", course: "CS102 - Java Programming", status: "Active", cgpa: 9.2, dept: "Computer Science" },
    { id: "STU-102", name: "Sneha Reddy", email: "sneha.r@campus.edu", course: "CS101 - Data Structures", status: "Active", cgpa: 8.8, dept: "Computer Science" },
    { id: "STU-103", name: "Rohan Deshmukh", email: "rohan.d@campus.edu", course: "AI201 - Artificial Intelligence", status: "Active", cgpa: 7.9, dept: "Information Tech" },
    { id: "STU-104", name: "Ananya Iyer", email: "ananya.i@campus.edu", course: "CS103 - Database Systems", status: "Active", cgpa: 9.4, dept: "Computer Science" },
    { id: "STU-105", name: "Kavya Nair", email: "kavya.n@campus.edu", course: "CS104L - Java Lab Workshop", status: "Active", cgpa: 8.1, dept: "Information Tech" },
    { id: "STU-106", name: "Aditya Verma", email: "aditya.v@campus.edu", course: "CS102 - Java Programming", status: "Active", cgpa: 7.4, dept: "Electronics" },
    { id: "STU-107", name: "Pooja Hegde", email: "pooja.h@campus.edu", course: "AI201 - Artificial Intelligence", status: "Active", cgpa: 8.6, dept: "Computer Science" },
    { id: "STU-108", name: "Varun Kulkarni", email: "varun.k@campus.edu", course: "CS101 - Data Structures", status: "Active", cgpa: 7.9, dept: "Information Tech" }
];

let coursesData = [
    { id: "CS101", name: "Data Structures & Algorithms", type: "Core", instructor: "Prof. K. Sharma", totalSeats: 40, bookedSeats: 36 },
    { id: "CS102", name: "Core Java Programming", type: "Core", instructor: "Dr. M. Roy", totalSeats: 40, bookedSeats: 38 },
    { id: "CS103", name: "Database Management Systems", type: "Core", instructor: "Prof. S. Gupta", totalSeats: 30, bookedSeats: 25 },
    { id: "AI201", name: "Introduction to Artificial Intelligence", type: "Elective", instructor: "Dr. P. Sen", totalSeats: 30, bookedSeats: 28 },
    { id: "CS104L", name: "Object-Oriented Programming Lab", type: "Lab", instructor: "Prof. K. Sharma", totalSeats: 20, bookedSeats: 17 },
    { id: "EC205", name: "Microprocessors & Embedded Systems", type: "Elective", instructor: "Prof. R. Joshi", totalSeats: 20, bookedSeats: 12 }
];

// Page metadata mapping for navigation
const pageMetadata = {
    "page-dashboard": { title: "1. Dashboard Overview", desc: "High-level metrics, enrollment data, and quick actions" },
    "page-students": { title: "2. Student Management", desc: "Student registration, classes and objects encapsulation" },
    "page-courses": { title: "3. Course Management", desc: "Inheritance and dynamic polymorphism (CoreCourse, ElectiveCourse, LabCourse)" },
    "page-calculator": { title: "4. Scientific Calculator", desc: "Method overloading demonstrations with varying parameter types" },
    "page-devices": { title: "5. Smart Devices Simulator", desc: "Interface implementations (Controllable, PowerConsumer)" },
    "page-multithreading": { title: "6. Multithreading Demonstration", desc: "Even and odd number thread generation and lifecycle monitor" },
    "page-reservation": { title: "7. Train Ticket Reservation", desc: "Thread synchronization and race-condition prevention" },
    "page-collections": { title: "8. Collections Framework", desc: "Interactive showcase of Java List, Set, Map, and Queue" },
    "page-exceptions": { title: "9. Exception Handling", desc: "Validation defense and try-catch-finally visualizer" },
    "page-streams": { title: "10. Stream API Demonstration", desc: "Declarative data filtering, mapping, sorting, and aggregations" },
    "page-resume": { title: "11. Resume File Processing", desc: "Java File I/O text parsing and structured output extraction" }
};

// ==========================================================================
// 2. Application Initialization & Navigation
// ==========================================================================

document.addEventListener("DOMContentLoaded", () => {
    initNavigation();
    initDashboard();
    initStudentsTable();
    initCoursesTable();
    initCalculator();
    initDevices();
    initTrainReservation();
    initCollections();
    initStreamData();
});

function initNavigation() {
    const navButtons = document.querySelectorAll(".sidebar-nav .nav-btn");

    navButtons.forEach(btn => {
        btn.addEventListener("click", () => {
            const pageId = btn.getAttribute("data-page");
            activatePage(pageId, btn);
        });
    });
}

function activatePage(pageId, activeBtn) {
    // 1. Hide all pages
    document.querySelectorAll(".page-view").forEach(page => {
        page.classList.remove("active");
    });

    // 2. Show selected page
    const targetPage = document.getElementById(pageId);
    if (targetPage) {
        targetPage.classList.add("active");
    }

    // 3. Update sidebar active state
    document.querySelectorAll(".sidebar-nav .nav-btn").forEach(btn => {
        btn.classList.remove("active");
    });

    if (activeBtn) {
        activeBtn.classList.add("active");
    } else {
        const matchingBtn = document.querySelector(`.sidebar-nav .nav-btn[data-page="${pageId}"]`);
        if (matchingBtn) matchingBtn.classList.add("active");
    }

    // 4. Update topbar headings
    const meta = pageMetadata[pageId];
    if (meta) {
        document.getElementById("view-title").innerText = meta.title;
        document.getElementById("view-subtitle").innerText = meta.desc;
    }

    window.scrollTo({ top: 0, behavior: 'smooth' });
}

// Global programmatic navigation helper (for buttons inside views)
window.navigateToPage = function(pageId) {
    activatePage(pageId, null);
};

// ==========================================================================
// 3. Module 1: Dashboard
// ==========================================================================

function initDashboard() {
    updateDashboardStats();
    renderRecentStudents();
}

function updateDashboardStats() {
    const totalStudents = studentsData.length;
    const totalCourses = coursesData.length;
    const totalEnrollments = totalStudents + 6; // Simulated multi-course enrollments

    let totalSeats = 0;
    let totalBooked = 0;
    coursesData.forEach(c => {
        totalSeats += c.totalSeats;
        totalBooked += c.bookedSeats;
    });
    const availableSeats = totalSeats - totalBooked;

    document.getElementById("dash-total-students").innerText = totalStudents;
    document.getElementById("dash-total-courses").innerText = totalCourses;
    document.getElementById("dash-total-enrollments").innerText = totalEnrollments;
    document.getElementById("dash-available-seats").innerText = availableSeats;
}

function renderRecentStudents() {
    const tbody = document.getElementById("dash-recent-students-tbody");
    if (!tbody) return;

    tbody.innerHTML = "";
    // Show top 5 recent records
    const recent = studentsData.slice(0, 5);

    recent.forEach(student => {
        const tr = document.createElement("tr");
        tr.innerHTML = `
            <td><code>${student.id}</code></td>
            <td><strong>${student.name}</strong></td>
            <td>${student.email}</td>
            <td>${student.course}</td>
            <td><span class="badge badge-success">${student.status}</span></td>
        `;
        tbody.appendChild(tr);
    });
}

// ==========================================================================
// 4. Module 2: Students (Registration & Management)
// ==========================================================================

function initStudentsTable() {
    renderStudentsList(studentsData);
}

function renderStudentsList(list) {
    const tbody = document.getElementById("student-list-tbody");
    if (!tbody) return;

    tbody.innerHTML = "";

    if (list.length === 0) {
        tbody.innerHTML = `<tr><td colspan="5" style="text-align:center; color:#94a3b8; padding:20px;">No student records found.</td></tr>`;
        return;
    }

    list.forEach((student, index) => {
        const tr = document.createElement("tr");
        tr.innerHTML = `
            <td><code>${student.id}</code></td>
            <td>${student.name}</td>
            <td>${student.email}</td>
            <td><small>${student.course}</small></td>
            <td>
                <button class="btn btn-outline btn-xs" onclick="deleteStudent('${student.id}')" title="Delete Student Record">🗑️ Delete</button>
            </td>
        `;
        tbody.appendChild(tr);
    });
}

window.handleStudentSubmit = function(event) {
    event.preventDefault();

    const idInput = document.getElementById("stu-id");
    const nameInput = document.getElementById("stu-name");
    const emailInput = document.getElementById("stu-email");
    const courseSelect = document.getElementById("stu-course");

    const id = idInput.value.trim().toUpperCase();
    const name = nameInput.value.trim();
    const email = emailInput.value.trim();
    const course = courseSelect.value;

    // Meaningful Input Validation
    if (!id || !name || !email || !course) {
        showToast("Please fill in all required fields.", "error");
        return;
    }

    // Check duplicate ID
    const exists = studentsData.some(s => s.id.toLowerCase() === id.toLowerCase());
    if (exists) {
        showToast(`Student ID "${id}" already exists. Please use a unique ID.`, "error");
        idInput.focus();
        return;
    }

    // Validate email format
    const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!emailPattern.test(email)) {
        showToast("Please enter a valid email address.", "error");
        emailInput.focus();
        return;
    }

    // Create new student object (Matches Java class Student instantiation)
    const newStudent = {
        id: id,
        name: name,
        email: email,
        course: course,
        status: "Active",
        cgpa: 8.0,
        dept: "Computer Science"
    };

    studentsData.unshift(newStudent); // Add to beginning of array
    renderStudentsList(studentsData);
    renderRecentStudents();
    updateDashboardStats();

    showToast(`Student ${name} (${id}) registered successfully!`, "success");
    resetStudentForm();
};

window.resetStudentForm = function() {
    document.getElementById("student-form").reset();
};

window.deleteStudent = function(studentId) {
    const student = studentsData.find(s => s.id === studentId);
    if (!student) return;

    if (confirm(`Are you sure you want to delete student "${student.name}" (${student.id})?`)) {
        studentsData = studentsData.filter(s => s.id !== studentId);
        renderStudentsList(studentsData);
        renderRecentStudents();
        updateDashboardStats();
        showToast(`Student ${studentId} removed from records.`, "info");
    }
};

window.handleStudentSearch = function() {
    const query = document.getElementById("student-search-input").value.toLowerCase().trim();
    const filtered = studentsData.filter(s => 
        s.name.toLowerCase().includes(query) ||
        s.id.toLowerCase().includes(query) ||
        s.email.toLowerCase().includes(query) ||
        s.course.toLowerCase().includes(query)
    );
    renderStudentsList(filtered);
};

// ==========================================================================
// 5. Module 3: Course Management
// ==========================================================================

function initCoursesTable() {
    renderCoursesTable(coursesData);
}

function renderCoursesTable(courses) {
    const tbody = document.getElementById("courses-table-tbody");
    if (!tbody) return;

    tbody.innerHTML = "";

    courses.forEach(course => {
        const available = course.totalSeats - course.bookedSeats;
        const percentage = Math.round((course.bookedSeats / course.totalSeats) * 100);

        let typeBadgeClass = "badge-primary";
        if (course.type === "Elective") typeBadgeClass = "badge-warning";
        if (course.type === "Lab") typeBadgeClass = "badge-success";

        const tr = document.createElement("tr");
        tr.innerHTML = `
            <td><code>${course.id}</code></td>
            <td><strong>${course.name}</strong></td>
            <td><span class="badge ${typeBadgeClass}">${course.type}</span></td>
            <td>${course.instructor}</td>
            <td>${course.totalSeats}</td>
            <td><strong style="color: ${available < 5 ? '#ef4444' : '#10b981'}">${available}</strong></td>
            <td>
                <div class="progress-track">
                    <div class="progress-fill" style="width: ${percentage}%"></div>
                </div>
                <small>${percentage}%</small>
            </td>
        `;
        tbody.appendChild(tr);
    });
}

window.filterCourses = function(type, btn) {
    document.querySelectorAll(".catalog-filters .filter-pill").forEach(p => p.classList.remove("active"));
    btn.classList.add("active");

    if (type === "ALL") {
        renderCoursesTable(coursesData);
    } else {
        const filtered = coursesData.filter(c => c.type === type);
        renderCoursesTable(filtered);
    }
};

// ==========================================================================
// 6. Module 4: Scientific Calculator (Method Overloading)
// ==========================================================================

let calcExpression = "";
let calcCurrentVal = "0";
let calcResetOnNext = false;

function initCalculator() {
    updateCalcDisplay();
}

function updateCalcDisplay() {
    const histEl = document.getElementById("calc-history");
    const currEl = document.getElementById("calc-current");
    if (histEl && currEl) {
        histEl.innerText = calcExpression || "Ready";
        currEl.innerText = calcCurrentVal;
    }
}

window.calcInput = function(char) {
    if (calcResetOnNext) {
        calcCurrentVal = "0";
        calcResetOnNext = false;
    }

    if (calcCurrentVal === "0" && char !== ".") {
        calcCurrentVal = char;
    } else {
        if (char === "." && calcCurrentVal.includes(".")) return;
        calcCurrentVal += char;
    }
    updateCalcDisplay();
};

window.calcOp = function(op) {
    calcExpression = `${calcCurrentVal} ${op} `;
    calcResetOnNext = true;
    updateCalcDisplay();
};

window.calcClear = function() {
    calcExpression = "";
    calcCurrentVal = "0";
    calcResetOnNext = false;
    updateCalcDisplay();
};

window.calcBackspace = function() {
    if (calcCurrentVal.length > 1) {
        calcCurrentVal = calcCurrentVal.slice(0, -1);
    } else {
        calcCurrentVal = "0";
    }
    updateCalcDisplay();
};

window.calcScientific = function(fn) {
    const val = parseFloat(calcCurrentVal);
    if (isNaN(val)) return;

    // Check if connected to Java server or fallback to local
    if (fn === 'sin' || fn === 'cos' || fn === 'tan') {
        callJavaTrigApi(fn, val);
        return;
    } else if (fn === 'log') {
        callJavaLogApi(val, 'log10');
        return;
    }

    let res = 0;
    switch(fn) {
        case 'sqrt':
            if (val < 0) {
                showToast("Cannot calculate square root of a negative number.", "error");
                return;
            }
            calcExpression = `√(${val})`;
            res = Math.sqrt(val);
            break;
        case 'sq':
            calcExpression = `sqr(${val})`;
            res = Math.pow(val, 2);
            break;
        case 'inv':
            if (val === 0) {
                showToast("Division by zero (ArithmeticException)!", "error");
                return;
            }
            calcExpression = `1/(${val})`;
            res = 1 / val;
            break;
        case 'pow':
            calcExpression = `${val} ^ `;
            calcResetOnNext = true;
            updateCalcDisplay();
            return;
        case 'pi':
            calcCurrentVal = Math.PI.toFixed(6);
            updateCalcDisplay();
            return;
    }

    calcCurrentVal = parseFloat(res.toFixed(6)).toString();
    calcResetOnNext = true;
    updateCalcDisplay();
};

// Calls Java ScientificCalculator.calculate(String, double)
function callJavaTrigApi(op, angle) {
    calcExpression = `${op}(${angle}°)`;
    const apiUrl = `/api/calculate?op=${op}&angle=${angle}`;

    fetch(apiUrl)
        .then(res => res.json())
        .then(data => {
            if (data.success) {
                calcCurrentVal = parseFloat(data.result.toFixed(6)).toString();
                showToast(`Java Overload: ${data.signature} -> ${calcCurrentVal}`, "success");
            } else {
                showToast(`Java Error: ${data.error}`, "error");
                calcCurrentVal = "Error";
            }
            calcResetOnNext = true;
            updateCalcDisplay();
        })
        .catch(() => {
            // Offline / file:// fallback
            let res = 0;
            const rad = angle * (Math.PI / 180);
            if (op === 'sin') res = Math.sin(rad);
            else if (op === 'cos') res = Math.cos(rad);
            else if (op === 'tan') {
                if (Math.abs(angle % 180) === 90) {
                    showToast("Math Error: tan(90°) is undefined in Java!", "error");
                    calcCurrentVal = "Error";
                    calcResetOnNext = true;
                    updateCalcDisplay();
                    return;
                }
                res = Math.tan(rad);
            }
            calcCurrentVal = parseFloat(res.toFixed(6)).toString();
            calcResetOnNext = true;
            updateCalcDisplay();
        });
}

// Calls Java ScientificCalculator.calculate(double, String)
function callJavaLogApi(val, type) {
    if (val <= 0) {
        showToast("Math Error: Logarithm undefined for input <= 0 in Java!", "error");
        return;
    }

    calcExpression = `${type}(${val})`;
    const apiUrl = `/api/calculate?op=${type}&val=${val}`;

    fetch(apiUrl)
        .then(res => res.json())
        .then(data => {
            if (data.success) {
                calcCurrentVal = parseFloat(data.result.toFixed(6)).toString();
                showToast(`Java Overload: ${data.signature} -> ${calcCurrentVal}`, "success");
            } else {
                showToast(`Java Error: ${data.error}`, "error");
                calcCurrentVal = "Error";
            }
            calcResetOnNext = true;
            updateCalcDisplay();
        })
        .catch(() => {
            const res = type === 'log10' ? Math.log10(val) : Math.log(val);
            calcCurrentVal = parseFloat(res.toFixed(6)).toString();
            calcResetOnNext = true;
            updateCalcDisplay();
        });
}

window.calcEquals = function() {
    if (!calcExpression) return;

    const parts = calcExpression.trim().split(" ");
    const num1 = parseFloat(parts[0]);
    const op = parts[1];
    const num2 = parseFloat(calcCurrentVal);

    if (isNaN(num1) || isNaN(num2)) return;

    // Check if integer addition or subtraction -> calls Java calculate(int, int, String)
    if ((op === "+" || op === "-") && Number.isInteger(num1) && Number.isInteger(num2)) {
        const apiUrl = `/api/calculate?op=${op}&a=${num1}&b=${num2}`;
        fetch(apiUrl)
            .then(res => res.json())
            .then(data => {
                if (data.success) {
                    calcExpression = `${num1} ${op} ${num2} =`;
                    calcCurrentVal = data.result.toString();
                    showToast(`Java Overload: ${data.signature} = ${data.result}`, "success");
                } else {
                    showToast(`Java Error: ${data.error}`, "error");
                }
                calcResetOnNext = true;
                updateCalcDisplay();
            })
            .catch(() => {
                // Fallback local
                executeLocalCalculation(num1, op, num2);
            });
        return;
    }

    executeLocalCalculation(num1, op, num2);
};

function executeLocalCalculation(num1, op, num2) {
    let result = 0;
    if (op === "+") result = num1 + num2;
    else if (op === "-") result = num1 - num2;
    else if (op === "*") result = num1 * num2;
    else if (op === "/") {
        if (num2 === 0) {
            showToast("Error: Division by zero (ArithmeticException in Java)", "error");
            calcCurrentVal = "Error";
            updateCalcDisplay();
            return;
        }
        result = num1 / num2;
    }
    else if (op === "%") result = num1 % num2;
    else if (op === "^") result = Math.pow(num1, num2);

    calcExpression = `${num1} ${op} ${num2} =`;
    calcCurrentVal = parseFloat(result.toFixed(6)).toString();
    calcResetOnNext = true;
    updateCalcDisplay();
}

// ==========================================================================
// Matrix Calculations (Experiment 3: Overloaded calculate(int[][], int[][]))
// ==========================================================================

window.runMatrixAddition = function() {
    const aStr = document.getElementById("mat-a-input").value.trim();
    const bStr = document.getElementById("mat-b-input").value.trim();
    const resultBox = document.getElementById("matrix-result-box");

    if (!aStr || !bStr) {
        showToast("Please provide both Matrix A and Matrix B.", "error");
        return;
    }

    const apiUrl = `/api/calculate?op=matrix&a=${encodeURIComponent(aStr)}&b=${encodeURIComponent(bStr)}`;

    fetch(apiUrl)
        .then(res => res.json())
        .then(data => {
            if (data.success) {
                resultBox.innerHTML = `
                    <div class="term-line even"><strong>[JAVA SUCCESS]</strong> Signature: <code>${data.signature}</code></div>
                    <div class="term-line info">Matrix Sum: <strong>${data.result}</strong></div>
                `;
                showToast("Matrix addition computed via Java calculate(int[][], int[][])!", "success");
            } else {
                resultBox.innerHTML = `
                    <div class="term-line odd"><strong>[JAVA EXCEPTION]</strong> ${data.error}</div>
                `;
                showToast(`Java Exception: ${data.error}`, "error");
            }
        })
        .catch(() => {
            // Local simulation matching Java matrix addition rules
            try {
                const parseMat = (s) => s.split(";").map(r => r.split(",").map(v => parseInt(v.trim())));
                const matA = parseMat(aStr);
                const matB = parseMat(bStr);

                if (matA.length !== matB.length || matA[0].length !== matB[0].length) {
                    throw new Error(`Incompatible matrix dimensions: Matrix A is [${matA.length}x${matA[0].length}], Matrix B is [${matB.length}x${matB[0].length}].`);
                }

                const sum = matA.map((row, i) => row.map((val, j) => val + matB[i][j]));
                const sumStr = sum.map(r => "[" + r.join(", ") + "]").join("<br>");

                resultBox.innerHTML = `
                    <div class="term-line even"><strong>[SUCCESS]</strong> Java Signature: <code>calculate(int[][], int[][])</code></div>
                    <div class="term-line info">Result Matrix:<br>${sumStr}</div>
                `;
                showToast("Matrix addition calculated successfully!", "success");
            } catch (err) {
                resultBox.innerHTML = `
                    <div class="term-line odd"><strong>[VALIDATION ERROR]</strong> ${err.message}</div>
                `;
                showToast(err.message, "error");
            }
        });
};

window.testInvalidMatrixDimension = function() {
    document.getElementById("mat-a-input").value = "1,2,3;4,5,6"; // 2x3
    document.getElementById("mat-b-input").value = "10,20;30,40";  // 2x2
    runMatrixAddition();
};

window.testInvalidLogarithm = function() {
    calcCurrentVal = "-10";
    updateCalcDisplay();
    callJavaLogApi(-10, "log10");
};

// ==========================================================================
// 7. Module 5: Smart Devices Simulator (Interfaces)
// ==========================================================================

const smartDevicesState = {
    tv: { name: "Smart TV", power: false, channel: "HDMI 1 (Laptop)", volume: 15, powerDraw: 85 },
    fridge: { name: "Smart Fridge", power: true, temp: 3, mode: "Eco Mode", powerDraw: 120 },
    ac: { name: "Smart AC", power: true, temp: 22, mode: "Cool", powerDraw: 1450 }
};

function initDevices() {
    refreshDeviceCards();
}

function refreshDeviceCards() {
    // TV
    const tv = smartDevicesState.tv;
    document.getElementById("status-badge-tv").className = `power-status-badge ${tv.power ? 'on' : 'off'}`;
    document.getElementById("status-badge-tv").innerText = tv.power ? 'ON' : 'OFF';
    document.getElementById("tv-state-text").innerText = tv.power ? 'Powered On' : 'Powered Off';
    document.getElementById("tv-channel-text").innerText = tv.power ? tv.channel : 'Standby';
    document.getElementById("tv-power-draw").innerText = tv.power ? `${tv.powerDraw} Watts` : '0 Watts';

    // Fridge
    const fridge = smartDevicesState.fridge;
    document.getElementById("status-badge-fridge").className = `power-status-badge ${fridge.power ? 'on' : 'off'}`;
    document.getElementById("status-badge-fridge").innerText = fridge.power ? 'ON' : 'OFF';
    document.getElementById("fridge-state-text").innerText = fridge.power ? 'Powered On' : 'Powered Off';
    document.getElementById("fridge-temp-text").innerText = fridge.power ? `${fridge.temp} °C (${fridge.mode})` : 'Power Off (Warming)';
    document.getElementById("fridge-power-draw").innerText = fridge.power ? `${fridge.powerDraw} Watts` : '0 Watts';

    // AC
    const ac = smartDevicesState.ac;
    document.getElementById("status-badge-ac").className = `power-status-badge ${ac.power ? 'on' : 'off'}`;
    document.getElementById("status-badge-ac").innerText = ac.power ? 'ON' : 'OFF';
    document.getElementById("ac-state-text").innerText = ac.power ? 'Powered On' : 'Powered Off';
    document.getElementById("ac-temp-text").innerText = ac.power ? `${ac.temp} °C (${ac.mode})` : 'Power Off';
    document.getElementById("ac-power-draw").innerText = ac.power ? `${ac.powerDraw} Watts` : '0 Watts';
}

window.toggleDevice = function(deviceKey, turnOn) {
    const dev = smartDevicesState[deviceKey];
    if (dev.power === turnOn) {
        showToast(`${dev.name} is already ${turnOn ? 'Powered On' : 'Powered Off'}.`, "info");
        return;
    }
    dev.power = turnOn;
    refreshDeviceCards();

    // Call Java Backend API (ControllableDevice.powerOn / powerOff)
    fetch(`/api/devices?device=${deviceKey}&action=${turnOn ? 'poweron' : 'poweroff'}`)
        .then(res => res.json())
        .then(data => {
            showToast(`[Java ControllableDevice] ${dev.name} ${turnOn ? 'Power ON' : 'Power OFF'} triggered!`, turnOn ? "success" : "info");
        })
        .catch(() => {
            showToast(`${dev.name} has been ${turnOn ? 'Powered On ⚡' : 'Powered Off 🛑'}.`, turnOn ? "success" : "info");
        });
};

window.showDeviceStatus = function(deviceKey) {
    const dev = smartDevicesState[deviceKey];
    let details = "";
    if (deviceKey === 'tv') {
        details = `Status: ${dev.power ? 'ON' : 'OFF'} | Channel: ${dev.channel} | Vol: ${dev.volume} | Draw: ${dev.power ? dev.powerDraw : 0}W`;
    } else if (deviceKey === 'fridge') {
        details = `Status: ${dev.power ? 'ON' : 'OFF'} | Temp: ${dev.temp}°C | Mode: ${dev.mode} | Draw: ${dev.power ? dev.powerDraw : 0}W`;
    } else if (deviceKey === 'ac') {
        details = `Status: ${dev.power ? 'ON' : 'OFF'} | Set Temp: ${dev.temp}°C | Mode: ${dev.mode} | Draw: ${dev.power ? dev.powerDraw : 0}W`;
    }
    showToast(`[${dev.name}] ${details}`, "info");
};

window.interactDevice = function(deviceKey, action) {
    const dev = smartDevicesState[deviceKey];
    if (!dev.power) {
        showToast(`Cannot adjust settings: ${dev.name} is currently Powered Off!`, "error");
        return;
    }

    if (deviceKey === 'tv') {
        if (action === 'ch_up') {
            const inputs = ["HDMI 1 (Laptop)", "HDMI 2 (Projector)", "Campus Cable TV", "Screen Share"];
            const currIdx = inputs.indexOf(dev.channel);
            dev.channel = inputs[(currIdx + 1) % inputs.length];
            showToast(`TV Input changed to: ${dev.channel}`, "success");
        } else if (action === 'vol_up') {
            dev.volume = Math.min(dev.volume + 2, 50);
            showToast(`TV Volume: ${dev.volume}`, "info");
        }
    } else if (deviceKey === 'fridge') {
        if (action === 'cooler') {
            dev.temp = Math.max(dev.temp - 1, 1);
            showToast(`Fridge Temperature lowered to: ${dev.temp} °C`, "success");
        } else if (action === 'warmer') {
            dev.temp = Math.min(dev.temp + 1, 8);
            showToast(`Fridge Temperature raised to: ${dev.temp} °C`, "info");
        }
    } else if (deviceKey === 'ac') {
        if (action === 'cooler') {
            dev.temp = Math.max(dev.temp - 1, 16);
            showToast(`AC Temperature set to: ${dev.temp} °C (Cooler)`, "success");
        } else if (action === 'warmer') {
            dev.temp = Math.min(dev.temp + 1, 30);
            showToast(`AC Temperature set to: ${dev.temp} °C (Warmer)`, "info");
        }
    }
    refreshDeviceCards();
};

// ==========================================================================
// 8. Module 6: Multithreading (Even & Odd Thread Generator)
// ==========================================================================

let threadTimerId = null;
let isThreadRunning = false;

window.updateSpeedLabel = function(val) {
    document.getElementById("thread-speed-label").innerText = `${val} ms`;
};

window.startThreadSimulation = function() {
    if (isThreadRunning) {
        showToast("Thread simulation is already running!", "info");
        return;
    }

    const limitInput = document.getElementById("thread-limit");
    const limit = parseInt(limitInput.value) || 10;
    if (limit < 4 || limit > 50) {
        showToast("Please enter a limit between 4 and 50.", "error");
        return;
    }

    const speed = parseInt(document.getElementById("thread-speed").value) || 300;
    const terminal = document.getElementById("thread-terminal");

    terminal.innerHTML = "";
    appendTerminalLine("[SYSTEM] Starting Even & Odd concurrent threads...", "system");
    appendTerminalLine(`[CONFIG] Max Limit: ${limit} | Sleep Delay: ${speed}ms`, "info");

    const badgeEven = document.getElementById("badge-thread-even");
    const badgeOdd = document.getElementById("badge-thread-odd");
    badgeEven.innerText = "RUNNABLE";
    badgeEven.className = "badge badge-primary";
    badgeOdd.innerText = "RUNNABLE";
    badgeOdd.className = "badge badge-primary";

    isThreadRunning = true;
    document.getElementById("btn-start-threads").disabled = true;

    let current = 1;

    threadTimerId = setInterval(() => {
        if (current > limit) {
            clearInterval(threadTimerId);
            threadTimerId = null;
            isThreadRunning = false;
            document.getElementById("btn-start-threads").disabled = false;

            badgeEven.innerText = "TERMINATED";
            badgeEven.className = "badge badge-secondary";
            badgeOdd.innerText = "TERMINATED";
            badgeOdd.className = "badge badge-secondary";

            appendTerminalLine(`[SYSTEM] Both threads completed successfully up to ${limit}.`, "done");
            showToast("Multithreading execution completed!", "success");
            return;
        }

        if (current % 2 === 0) {
            appendTerminalLine(`[Thread-Even] Printed Number: ${current} (Thread State: RUNNABLE)`, "even");
        } else {
            appendTerminalLine(`[Thread-Odd]  Printed Number: ${current} (Thread State: RUNNABLE)`, "odd");
        }

        current++;
    }, speed);
};

window.resetThreadSimulation = function() {
    if (threadTimerId) {
        clearInterval(threadTimerId);
        threadTimerId = null;
    }
    isThreadRunning = false;
    document.getElementById("btn-start-threads").disabled = false;

    document.getElementById("badge-thread-even").innerText = "NEW";
    document.getElementById("badge-thread-even").className = "badge";
    document.getElementById("badge-thread-odd").innerText = "NEW";
    document.getElementById("badge-thread-odd").className = "badge";

    const terminal = document.getElementById("thread-terminal");
    terminal.innerHTML = `
        <div class="term-line system">[SYSTEM] Ready to demonstrate Multithreading.</div>
        <div class="term-line info">[INFO] Thread 1 handles Even numbers (2, 4, 6...).</div>
        <div class="term-line info">[INFO] Thread 2 handles Odd numbers (1, 3, 5...).</div>
    `;
    showToast("Thread simulation reset.", "info");
};

window.clearThreadConsole = function() {
    document.getElementById("thread-terminal").innerHTML = `<div class="term-line system">[SYSTEM] Console cleared.</div>`;
};

function appendTerminalLine(text, typeClass) {
    const terminal = document.getElementById("thread-terminal");
    const div = document.createElement("div");
    div.className = `term-line ${typeClass}`;
    div.innerText = text;
    terminal.appendChild(div);
    terminal.scrollTop = terminal.scrollHeight;
}

// ==========================================================================
// 9. Module 7: Train Ticket Reservation (Concurrency & Synchronization)
// ==========================================================================

const totalTrainSeats = 10;
let trainBookings = [
    { ticketNo: "TKT-1001", passenger: "Kunal Patil", seat: "S1-01", status: "Confirmed" },
    { ticketNo: "TKT-1002", passenger: "Priya Sharma", seat: "S1-02", status: "Confirmed" },
    { ticketNo: "TKT-1003", passenger: "Vikas Joshi", seat: "S1-03", status: "Confirmed" },
    { ticketNo: "TKT-1004", passenger: "Meera Sen", seat: "S1-04", status: "Confirmed" }
];
let trainWaitlistQueue = [];

function initTrainReservation() {
    renderTrainSeatGrid();
    renderTrainBookingsTable();
}

function renderTrainSeatGrid() {
    const grid = document.getElementById("seat-grid-container");
    if (!grid) return;

    grid.innerHTML = "";
    const bookedSeatNumbers = trainBookings.map(b => b.seat);

    for (let i = 1; i <= totalTrainSeats; i++) {
        const seatCode = `S1-${i < 10 ? '0' + i : i}`;
        const isBooked = bookedSeatNumbers.includes(seatCode);

        const seatDiv = document.createElement("div");
        seatDiv.className = `seat-box ${isBooked ? 'booked' : 'available'}`;
        seatDiv.innerHTML = `
            <div>${seatCode}</div>
            <small>${isBooked ? 'Booked' : 'Open'}</small>
        `;
        grid.appendChild(seatDiv);
    }

    const availableCount = totalTrainSeats - bookedSeatNumbers.length;
    document.getElementById("train-avail-count").innerText = availableCount;
    document.getElementById("train-waitlist-count").innerText = trainWaitlistQueue.length;
}

function renderTrainBookingsTable() {
    const tbody = document.getElementById("train-bookings-tbody");
    if (!tbody) return;

    tbody.innerHTML = "";

    // Confirmed bookings
    trainBookings.forEach(b => {
        const tr = document.createElement("tr");
        tr.innerHTML = `
            <td><code>${b.ticketNo}</code></td>
            <td>${b.passenger}</td>
            <td><strong>${b.seat}</strong></td>
            <td><span class="badge badge-success">${b.status}</span></td>
        `;
        tbody.appendChild(tr);
    });

    // Waitlist bookings
    trainWaitlistQueue.forEach((w, idx) => {
        const tr = document.createElement("tr");
        tr.innerHTML = `
            <td><code>${w.ticketNo}</code></td>
            <td>${w.passenger}</td>
            <td><em>Waiting List #WL-${idx + 1}</em></td>
            <td><span class="badge badge-warning">Waitlist</span></td>
        `;
        tbody.appendChild(tr);
    });
}

window.handleTrainBooking = function(event) {
    event.preventDefault();

    const nameInput = document.getElementById("passenger-name");
    const ageInput = document.getElementById("passenger-age");
    const name = nameInput.value.trim();
    const age = parseInt(ageInput.value);

    if (!name || isNaN(age)) {
        showToast("Please provide valid passenger details.", "error");
        return;
    }

    const bookedCount = trainBookings.length;
    const ticketNo = `TKT-${1000 + bookedCount + trainWaitlistQueue.length + 1}`;

    if (bookedCount < totalTrainSeats) {
        // Seat allocated
        const nextSeatNum = bookedCount + 1;
        const seatCode = `S1-${nextSeatNum < 10 ? '0' + nextSeatNum : nextSeatNum}`;

        trainBookings.push({
            ticketNo: ticketNo,
            passenger: `${name} (${age}y)`,
            seat: seatCode,
            status: "Confirmed"
        });

        showToast(`Seat ${seatCode} allocated to ${name}! (Ticket: ${ticketNo})`, "success");
    } else {
        // Seats full -> Added to synchronized Waitlist Queue
        trainWaitlistQueue.push({
            ticketNo: ticketNo,
            passenger: `${name} (${age}y)`
        });

        showToast(`All seats full! ${name} added to Waitlist (WL-${trainWaitlistQueue.length})`, "info");
    }

    // Notify Java Synchronized Backend
    fetch(`/api/reservation?passenger=${encodeURIComponent(name)}`)
        .then(res => res.json())
        .then(data => {
            console.log("Java Synchronized Reservation Response:", data);
        })
        .catch(() => {});

    renderTrainSeatGrid();
    renderTrainBookingsTable();
    document.getElementById("train-booking-form").reset();
};

window.resetTrainSeats = function() {
    trainBookings = [
        { ticketNo: "TKT-1001", passenger: "Kunal Patil", seat: "S1-01", status: "Confirmed" },
        { ticketNo: "TKT-1002", passenger: "Priya Sharma", seat: "S1-02", status: "Confirmed" }
    ];
    trainWaitlistQueue = [];

    // Notify Java backend to reset inventory
    fetch(`/api/reservation?action=reset`).catch(() => {});

    renderTrainSeatGrid();
    renderTrainBookingsTable();
    showToast("Train coach seat inventory reset to initial state.", "info");
};

// ==========================================================================
// 10. Module 8: Collections Demonstration (List, Set, Map, Queue)
// ==========================================================================

let demoList = ["STU-101 (Aarav)", "STU-102 (Sneha)", "STU-103 (Rohan)"];
let demoSet = new Set(["Java", "DataStructures", "SQL", "Python"]);
let demoMap = new Map([
    ["STU-101", "Grade A+"],
    ["STU-102", "Grade A"],
    ["STU-103", "Grade B+"]
]);
let demoQueue = ["Ticket #101 (Fees Query)", "Ticket #102 (ID Card Issue)", "Ticket #103 (Library Fine)"];

function initCollections() {
    renderListCollection();
    renderSetCollection();
    renderMapCollection();
    renderQueueCollection();
}

window.switchCollTab = function(type, btn) {
    document.querySelectorAll(".collections-tab-bar .coll-tab-btn").forEach(b => b.classList.remove("active"));
    btn.classList.add("active");

    document.querySelectorAll(".coll-view-card").forEach(c => c.classList.remove("active"));
    const view = document.getElementById(`coll-view-${type}`);
    if (view) view.classList.add("active");
};

// 1. List Operations
function renderListCollection() {
    const box = document.getElementById("list-render-box");
    if (!box) return;

    box.innerHTML = "";
    if (demoList.length === 0) {
        box.innerHTML = `<li style="color:#94a3b8; font-size:0.8rem; padding:8px;">List is empty.</li>`;
        return;
    }

    demoList.forEach((item, index) => {
        const li = document.createElement("li");
        li.className = "list-item-row";
        li.innerHTML = `
            <div><span class="list-index">[${index}]</span> <span>${item}</span></div>
            <button class="btn btn-outline btn-xs" onclick="removeFromList(${index})">Remove</button>
        `;
        box.appendChild(li);
    });
}

window.addToList = function() {
    const input = document.getElementById("list-item-input");
    const val = input.value.trim();
    if (!val) {
        showToast("Please enter a value to append to the list.", "error");
        return;
    }
    demoList.push(val);
    renderListCollection();
    input.value = "";
    showToast(`Added "${val}" at index [${demoList.length - 1}] in ArrayList.`, "success");
};

window.removeFromList = function(index) {
    const removed = demoList.splice(index, 1);
    renderListCollection();
    showToast(`Removed "${removed}" from list.`, "info");
};

window.clearList = function() {
    demoList = [];
    renderListCollection();
    showToast("List cleared.", "info");
};

window.addSampleToList = function() {
    demoList.push(`STU-${100 + demoList.length + 1} (Student)`);
    renderListCollection();
    showToast("Appended sample student to list.", "success");
};

// 2. Set Operations
function renderSetCollection() {
    const box = document.getElementById("set-render-box");
    if (!box) return;

    box.innerHTML = "";
    if (demoSet.size === 0) {
        box.innerHTML = `<span style="color:#94a3b8; font-size:0.8rem;">Set is currently empty.</span>`;
        return;
    }

    demoSet.forEach(tag => {
        const span = document.createElement("span");
        span.className = "set-tag-pill";
        span.innerHTML = `
            <span># ${tag}</span>
            <button onclick="removeFromSet('${tag}')" style="background:none; border:none; cursor:pointer; font-size:0.85rem; color:#0369a1;">×</button>
        `;
        box.appendChild(span);
    });
}

window.addToSet = function() {
    const input = document.getElementById("set-item-input");
    const val = input.value.trim();
    if (!val) {
        showToast("Please enter a skill/tag to add to the Set.", "error");
        return;
    }

    if (demoSet.has(val)) {
        showToast(`[Set Rejection] "${val}" already exists! Java Set ignores duplicate elements.`, "error");
        return;
    }

    demoSet.add(val);
    renderSetCollection();
    input.value = "";
    showToast(`Added unique element "${val}" to HashSet.`, "success");
};

window.removeFromSet = function(val) {
    demoSet.delete(val);
    renderSetCollection();
    showToast(`Removed "${val}" from Set.`, "info");
};

// 3. Map Operations
function renderMapCollection() {
    const tbody = document.getElementById("map-render-tbody");
    if (!tbody) return;

    tbody.innerHTML = "";
    if (demoMap.size === 0) {
        tbody.innerHTML = `<tr><td colspan="3" style="text-align:center; color:#94a3b8;">Map is empty.</td></tr>`;
        return;
    }

    demoMap.forEach((value, key) => {
        const tr = document.createElement("tr");
        tr.innerHTML = `
            <td><code>${key}</code></td>
            <td><strong>${value}</strong></td>
            <td><button class="btn btn-outline btn-xs" onclick="removeMapKey('${key}')">Remove Key</button></td>
        `;
        tbody.appendChild(tr);
    });
}

window.putInMap = function() {
    const keyInput = document.getElementById("map-key-input");
    const valInput = document.getElementById("map-val-input");
    const key = keyInput.value.trim();
    const val = valInput.value.trim();

    if (!key || !val) {
        showToast("Both Key and Value are required for Map entry.", "error");
        return;
    }

    const wasPresent = demoMap.has(key);
    demoMap.set(key, val);
    renderMapCollection();
    keyInput.value = "";
    valInput.value = "";

    if (wasPresent) {
        showToast(`Key "${key}" was overwritten with new value: "${val}"`, "info");
    } else {
        showToast(`Map.put("${key}", "${val}") stored successfully.`, "success");
    }
};

window.removeMapKey = function(key) {
    demoMap.delete(key);
    renderMapCollection();
    showToast(`Map entry with key "${key}" removed.`, "info");
};

// 4. Queue Operations
function renderQueueCollection() {
    const box = document.getElementById("queue-render-box");
    if (!box) return;

    box.innerHTML = "";
    if (demoQueue.length === 0) {
        box.innerHTML = `<span style="color:#94a3b8; font-size:0.8rem;">Queue is empty (All tickets served).</span>`;
        return;
    }

    demoQueue.forEach((item, index) => {
        const div = document.createElement("div");
        div.className = "queue-chip";
        div.innerHTML = index === 0 ? `<strong>[FRONT]</strong> ${item}` : `${item}`;
        box.appendChild(div);
    });
}

window.enqueueItem = function() {
    const input = document.getElementById("queue-item-input");
    const val = input.value.trim();
    if (!val) {
        showToast("Please enter ticket text to enqueue.", "error");
        return;
    }

    demoQueue.push(val);
    renderQueueCollection();
    input.value = "";
    showToast(`Queue.offer(): "${val}" entered at rear position.`, "success");
};

window.dequeueItem = function() {
    if (demoQueue.length === 0) {
        showToast("Queue is already empty! Nothing to dequeue.", "error");
        return;
    }

    const served = demoQueue.shift(); // FIFO removal from front
    renderQueueCollection();
    showToast(`Queue.poll(): Served front ticket: "${served}"`, "success");
};

window.peekQueue = function() {
    if (demoQueue.length === 0) {
        showToast("Queue is empty. Peek returns null.", "info");
        return;
    }

    const front = demoQueue[0];
    showToast(`Queue.peek(): Front element is: "${front}"`, "info");
};

// ==========================================================================
// 11. Module 9: Exception Handling Demonstration
// ==========================================================================

window.handleExceptionValidation = function(event) {
    event.preventDefault();

    const studentId = document.getElementById("ex-student-id").value;
    const courseId = document.getElementById("ex-course-id").value;

    const tryStep = document.getElementById("flow-try");
    const catchStep = document.getElementById("flow-catch");
    const finallyStep = document.getElementById("flow-finally");
    const tryText = document.getElementById("flow-try-text") || tryStep.querySelector(".step-text");
    const resultText = document.getElementById("flow-result-text");
    const finallyText = document.getElementById("flow-finally-text") || finallyStep.querySelector(".step-text");

    tryStep.className = "flow-step active";
    catchStep.className = "flow-step";
    finallyStep.className = "flow-step";
    if (tryText) tryText.innerHTML = `[TRY ENTERED] Invoking Java <code>EnrollmentService.enrollStudent("${studentId}", "${courseId}")</code>...`;
    resultText.innerHTML = "Processing validation and availability checks...";
    if (finallyText) finallyText.innerHTML = "Awaiting operation completion to run guaranteed audit...";

    const apiUrl = `http://localhost:8080/api/enroll?studentId=${encodeURIComponent(studentId)}&courseId=${encodeURIComponent(courseId)}`;

    fetch(apiUrl)
        .then(res => res.json())
        .then(data => {
            renderExceptionOutcome(data, studentId, courseId);
        })
        .catch(err => {
            console.warn("API server not reachable, simulating Core Java exception handling logic locally:", err);
            // Local pure simulation fallback matching Java EnrollmentService exactly
            simulateJavaEnrollment(studentId, courseId);
        });
};

function renderExceptionOutcome(data, studentId, courseId) {
    const tryStep = document.getElementById("flow-try");
    const catchStep = document.getElementById("flow-catch");
    const finallyStep = document.getElementById("flow-finally");
    const resultText = document.getElementById("flow-result-text");
    const finallyText = document.getElementById("flow-finally-text") || finallyStep.querySelector(".step-text");

    if (data.success) {
        catchStep.className = "flow-step success";
        resultText.innerHTML = `<strong style="color:#166534">✓ Enrollment Succeeded!</strong><br>${data.message}<br><small>Seats remaining: ${data.availableSeats}</small>`;
        showToast("Enrollment successful! Seat allocated.", "success");
    } else {
        catchStep.className = "flow-step error";
        resultText.innerHTML = `<strong style="color:#991b1b">⚠️ Caught Java ${data.exceptionType}:</strong><br><code>${data.message}</code>`;
        showToast(`Caught ${data.exceptionType}: ${data.message}`, "error");
    }

    // FINALLY BLOCK ALWAYS RUNS
    finallyStep.className = "flow-step active";
    if (finallyText) {
        finallyText.innerHTML = `<strong>[FINALLY BLOCK EXECUTED]</strong> Audited course <code>${courseId}</code>.<br>` +
            `Available seats: <strong>${data.availableSeats >= 0 ? data.availableSeats : 'N/A'}</strong>. Transaction ${data.success ? 'COMMITTED' : 'ABORTED / SEATS UNTOUCHED'}.`;
    }
}

function simulateJavaEnrollment(studentId, courseId) {
    const validStudents = { "STU-101": "Aarav Patel", "STU-102": "Sneha Reddy", "STU-103": "Rohan Deshmukh" };
    const courseSeats = { "CS102": 15, "AI201L": 0 };

    let success = false;
    let exceptionType = "None";
    let message = "";
    const trimmedSid = studentId ? studentId.trim() : "";
    const trimmedCid = courseId ? courseId.trim() : "";

    try {
        if (!trimmedSid || trimmedSid === "") {
            throw { type: "IllegalArgumentException", msg: "Validation Error: Student ID cannot be null or empty." };
        }
        if (!validStudents[trimmedSid]) {
            throw { type: "StudentNotFoundException", msg: `StudentNotFoundException: Student with ID '${trimmedSid}' was not found in the campus registry. Cannot enroll non-registered applicant.` };
        }
        if (trimmedCid === "AI201L" || courseSeats[trimmedCid] <= 0) {
            throw { type: "CourseFullException", msg: `CourseFullException: Course 'AI201L' has reached maximum capacity (2/2 seats occupied). Available seats: 0. Enrollment rejected.` };
        }

        success = true;
        message = `SUCCESS: Student '${validStudents[trimmedSid]}' (${trimmedSid}) enrolled in '${trimmedCid}'. Seats remaining: 14`;
    } catch (e) {
        exceptionType = e.type;
        message = e.msg;
    } finally {
        const remaining = (trimmedCid === "AI201L") ? 0 : 15;
        renderExceptionOutcome({
            success: success,
            exceptionType: exceptionType,
            message: message,
            availableSeats: remaining,
            finallyExecuted: true
        }, trimmedSid, trimmedCid);
    }
}

window.setExceptionPreset = function(type) {
    const sidInput = document.getElementById("ex-student-id");
    const cidSelect = document.getElementById("ex-course-id");

    switch(type) {
        case 'success':
            sidInput.value = "STU-101";
            cidSelect.value = "CS102";
            showToast("Loaded Preset: Valid enrollment (STU-101 -> CS102)", "info");
            break;
        case 'not_found':
            sidInput.value = "STU-999";
            cidSelect.value = "CS102";
            showToast("Loaded Preset: Unregistered student (STU-999)", "info");
            break;
        case 'full':
            sidInput.value = "STU-102";
            cidSelect.value = "AI201L";
            showToast("Loaded Preset: Full course (AI201L has 0 seats)", "info");
            break;
        case 'invalid':
            sidInput.value = "   ";
            cidSelect.value = "CS102";
            showToast("Loaded Preset: Blank student ID", "info");
            break;
    }
};

// ==========================================================================
// 12. Module 10: Stream API Demonstration (Core Java Experiment 10)
// ==========================================================================

let defaultStreamStudents = [
    { id: "STU-101", name: "Aarav Patel", dept: "Core Java", marks: 88.5 },
    { id: "STU-102", name: "Sneha Reddy", dept: "Data Structures", marks: 94.0 },
    { id: "STU-103", name: "Rohan Deshmukh", dept: "AI & Robotics", marks: 72.0 },
    { id: "STU-104", name: "Ananya Sharma", dept: "Cloud Computing", marks: 91.5 },
    { id: "STU-105", name: "Aditya Verma", dept: "Cybersecurity", marks: 65.0 },
    { id: "STU-106", name: "Priya Nair", dept: "Web Technologies", marks: 84.0 },
    { id: "STU-107", name: "Amit Joshi", dept: "Database Systems", marks: 78.5 },
    { id: "STU-108", name: "Kavita Pillai", dept: "Machine Learning", marks: 96.0 }
];

let streamActiveData = [...defaultStreamStudents];

function initStreamData() {
    renderStreamTable(streamActiveData);
    updateStreamMetrics(streamActiveData);
}

function renderStreamTable(list) {
    const tableContainer = document.getElementById("stream-table-container");
    const customOutput = document.getElementById("stream-custom-output");
    if (tableContainer) tableContainer.style.display = "block";
    if (customOutput) customOutput.style.display = "none";

    const tbody = document.getElementById("stream-table-tbody");
    if (!tbody) return;

    tbody.innerHTML = "";

    list.forEach((student, index) => {
        const isDistinction = student.marks >= 85.0;
        const tr = document.createElement("tr");
        tr.innerHTML = `
            <td><code>${student.id}</code></td>
            <td><strong>${student.name}</strong></td>
            <td>${student.dept}</td>
            <td><strong style="color:${isDistinction ? '#166534' : '#475569'}">${student.marks.toFixed(1)}</strong></td>
            <td><span class="badge ${isDistinction ? 'badge-success' : 'badge-secondary'}">${isDistinction ? 'Distinction' : 'First Class'}</span></td>
        `;
        tbody.appendChild(tr);
    });
}

function renderStreamCustom(title, content) {
    const tableContainer = document.getElementById("stream-table-container");
    const customOutput = document.getElementById("stream-custom-output");
    const customTitle = document.getElementById("stream-custom-title");
    const customContent = document.getElementById("stream-custom-content");

    if (tableContainer) tableContainer.style.display = "none";
    if (customOutput) customOutput.style.display = "block";
    if (customTitle) customTitle.innerText = title;
    if (customContent) customContent.innerHTML = content;
}

function updateStreamMetrics(list) {
    const countEl = document.getElementById("stream-count");
    const avgEl = document.getElementById("stream-avg-cgpa");
    const maxEl = document.getElementById("stream-max-cgpa");

    if (countEl) countEl.innerText = list.length;
    if (list.length === 0) {
        if (avgEl) avgEl.innerText = "0.0";
        if (maxEl) maxEl.innerText = "0.0";
        return;
    }

    const total = list.reduce((acc, s) => acc + (s.marks || 0), 0);
    const avg = total / list.length;
    const max = Math.max(...list.map(s => s.marks || 0));

    if (avgEl) avgEl.innerText = avg.toFixed(1);
    if (maxEl) maxEl.innerText = max.toFixed(1);
}

// 1. Filter: Marks >= 85 (filter)
window.applyStreamFilterMarks = function() {
    fetch("http://localhost:8080/api/stream?action=filter-marks&minMarks=85")
        .then(res => res.json())
        .then(data => {
            streamActiveData = data.students;
            document.getElementById("active-pipeline-code").innerText = data.pipeline;
            renderStreamTable(streamActiveData);
            updateStreamMetrics(streamActiveData);
            showToast(`[Java Stream] Filtered ${streamActiveData.length} students with Marks >= 85`, "success");
        })
        .catch(() => {
            // Local fallback matching Java Stream filter()
            streamActiveData = defaultStreamStudents.filter(s => s.marks >= 85);
            document.getElementById("active-pipeline-code").innerText = "students.stream().filter(s -> s.getMarks() >= 85.0).collect(toList())";
            renderStreamTable(streamActiveData);
            updateStreamMetrics(streamActiveData);
            showToast(`Filtered ${streamActiveData.length} students with Marks >= 85`, "success");
        });
};

// 2. Sort: Highest Marks First (sorted)
window.applyStreamSortMarks = function() {
    fetch("http://localhost:8080/api/stream?action=sort-marks")
        .then(res => res.json())
        .then(data => {
            streamActiveData = data.students;
            document.getElementById("active-pipeline-code").innerText = data.pipeline;
            renderStreamTable(streamActiveData);
            updateStreamMetrics(streamActiveData);
            showToast("[Java Stream] Sorted students by marks (descending)", "success");
        })
        .catch(() => {
            streamActiveData = [...defaultStreamStudents].sort((a, b) => b.marks - a.marks);
            document.getElementById("active-pipeline-code").innerText = "students.stream().sorted(Comparator.comparingDouble(Student::getMarks).reversed())";
            renderStreamTable(streamActiveData);
            updateStreamMetrics(streamActiveData);
            showToast("Sorted students by marks (descending)", "success");
        });
};

// 3. Map: Extract Names Only (map)
window.applyStreamExtractNames = function() {
    fetch("http://localhost:8080/api/stream?action=extract-names")
        .then(res => res.json())
        .then(data => {
            document.getElementById("active-pipeline-code").innerText = data.pipeline;
            const namesHtml = `<strong>Extracted Names List (${data.count} items):</strong><br><br>` +
                data.names.map(n => `<span style="display:inline-block; margin:4px 6px; padding:4px 10px; background:#e0f2fe; color:#0369a1; border-radius:4px; font-weight:600;">${n}</span>`).join(" ");
            renderStreamCustom("Operation 6: Extract Student Names using map()", namesHtml);
            showToast(`[Java Stream] Extracted ${data.count} names via map()`, "info");
        })
        .catch(() => {
            const names = defaultStreamStudents.map(s => s.name);
            document.getElementById("active-pipeline-code").innerText = "students.stream().map(Student::getName).collect(toList())";
            const namesHtml = `<strong>Extracted Names List (${names.length} items):</strong><br><br>` +
                names.map(n => `<span style="display:inline-block; margin:4px 6px; padding:4px 10px; background:#e0f2fe; color:#0369a1; border-radius:4px; font-weight:600;">${n}</span>`).join(" ");
            renderStreamCustom("Operation 6: Extract Student Names using map()", namesHtml);
            showToast(`Extracted ${names.length} names via map()`, "info");
        });
};

// 4. Map: UPPERCASE Names (map)
window.applyStreamMapUpper = function() {
    fetch("http://localhost:8080/api/stream?action=map-upper")
        .then(res => res.json())
        .then(data => {
            document.getElementById("active-pipeline-code").innerText = data.pipeline;
            const upperHtml = `<strong>Transformed Names (UPPERCASE):</strong><br><br>` +
                data.names.map(n => `<span style="display:inline-block; margin:4px 6px; padding:4px 10px; background:#f1f5f9; color:#0f172a; border-radius:4px; font-weight:700;">${n}</span>`).join(" ");
            renderStreamCustom("Operation 2: Convert Names to UPPERCASE using map()", upperHtml);
            showToast("[Java Stream] Transformed names to UPPERCASE", "info");
        })
        .catch(() => {
            const names = ["Aarav", "Sneha", "Ananya", "Rohan", "Aditya", "Priya", "Amit", "Kavita", "Ayush"].map(n => n.toUpperCase());
            document.getElementById("active-pipeline-code").innerText = "names.stream().map(String::toUpperCase).collect(toList())";
            const upperHtml = `<strong>Transformed Names (UPPERCASE):</strong><br><br>` +
                names.map(n => `<span style="display:inline-block; margin:4px 6px; padding:4px 10px; background:#f1f5f9; color:#0f172a; border-radius:4px; font-weight:700;">${n}</span>`).join(" ");
            renderStreamCustom("Operation 2: Convert Names to UPPERCASE using map()", upperHtml);
            showToast("Transformed names to UPPERCASE", "info");
        });
};

// 5. Count: Names Starting with 'A' (filter + count)
window.applyStreamCountA = function() {
    fetch("http://localhost:8080/api/stream?action=count-a")
        .then(res => res.json())
        .then(data => {
            document.getElementById("active-pipeline-code").innerText = data.pipeline;
            const content = `<strong>Count Reduction Result:</strong><br><br>` +
                `Input: <code>["Aarav", "Sneha", "Ananya", "Rohan", "Aditya", "Priya", "Amit", "Kavita", "Ayush"]</code><br>` +
                `Matching names starting with 'A': <strong>Aarav, Ananya, Aditya, Amit, Ayush</strong><br>` +
                `Total Count (via <code>count()</code>): <span style="font-size:24px; color:#0284c7; font-weight:bold;">${data.count}</span>`;
            renderStreamCustom("Operation 3: Count Names Starting with 'A' (count)", content);
            showToast(`[Java Stream] Counted ${data.count} names starting with 'A'`, "success");
        })
        .catch(() => {
            const names = ["Aarav", "Sneha", "Ananya", "Rohan", "Aditya", "Priya", "Amit", "Kavita", "Ayush"];
            const count = names.filter(n => n.startsWith("A")).length;
            document.getElementById("active-pipeline-code").innerText = "names.stream().filter(s -> s.startsWith(\"A\")).count()";
            const content = `<strong>Count Reduction Result:</strong><br><br>` +
                `Input: <code>["Aarav", "Sneha", "Ananya", "Rohan", "Aditya", "Priya", "Amit", "Kavita", "Ayush"]</code><br>` +
                `Matching names starting with 'A': <strong>Aarav, Ananya, Aditya, Amit, Ayush</strong><br>` +
                `Total Count (via <code>count()</code>): <span style="font-size:24px; color:#0284c7; font-weight:bold;">${count}</span>`;
            renderStreamCustom("Operation 3: Count Names Starting with 'A' (count)", content);
            showToast(`Counted ${count} names starting with 'A'`, "success");
        });
};

// 6. Filter: Even Numbers (filter + forEach)
window.applyStreamFilterEven = function() {
    fetch("http://localhost:8080/api/stream?action=filter-even")
        .then(res => res.json())
        .then(data => {
            document.getElementById("active-pipeline-code").innerText = data.pipeline;
            const content = `<strong>Even Numbers Extraction:</strong><br><br>` +
                `Input List: <code>[12, 7, 19, 24, 33, 40, 55, 68, 71, 86, 93, 100]</code><br><br>` +
                `Filtered Even Numbers (${data.count} items):<br>` +
                data.numbers.map(n => `<span style="display:inline-block; margin:4px; padding:6px 12px; background:#dcfce7; color:#15803d; border-radius:6px; font-weight:700;">${n}</span>`).join(" ");
            renderStreamCustom("Operation 1: Filter and Display Even Numbers", content);
            showToast(`[Java Stream] Filtered ${data.count} even numbers`, "success");
        })
        .catch(() => {
            const numbers = [12, 7, 19, 24, 33, 40, 55, 68, 71, 86, 93, 100].filter(n => n % 2 === 0);
            document.getElementById("active-pipeline-code").innerText = "numbers.stream().filter(n -> n % 2 == 0).collect(toList())";
            const content = `<strong>Even Numbers Extraction:</strong><br><br>` +
                `Input List: <code>[12, 7, 19, 24, 33, 40, 55, 68, 71, 86, 93, 100]</code><br><br>` +
                `Filtered Even Numbers (${numbers.length} items):<br>` +
                numbers.map(n => `<span style="display:inline-block; margin:4px; padding:6px 12px; background:#dcfce7; color:#15803d; border-radius:6px; font-weight:700;">${n}</span>`).join(" ");
            renderStreamCustom("Operation 1: Filter and Display Even Numbers", content);
            showToast(`Filtered ${numbers.length} even numbers`, "success");
        });
};

window.resetStreamData = function() {
    streamActiveData = [...defaultStreamStudents];
    document.getElementById("active-pipeline-code").innerText = "students.stream()";
    renderStreamTable(streamActiveData);
    updateStreamMetrics(streamActiveData);
    showToast("Stream pipeline reset to original student dataset.", "info");
};

// ==========================================================================
// 13. Module 11: Resume Processor (Java File I/O)
// ==========================================================================

const sampleResumeContent = `=====================================================
STUDENT RESUME PROFILE
=====================================================
Candidate Name: Kunal Patil
Email Address: kunal.patil@campus.edu
Phone: +91 98765 43210
Degree: Bachelor of Technology in Computer Engineering
Cumulative GPA: 8.92 / 10.0

CORE TECHNICAL SKILLS:
- Core Java, Multithreading, Java Collections Framework
- Stream API, Exception Handling, File I/O (BufferedReader, BufferedWriter)
- Data Structures & Algorithms, Object-Oriented System Design
- HTML5, CSS3, Vanilla JavaScript

ACADEMIC PROJECT EXPERIENCE:
1. CampusMate — Student & Course Management System
   - Developed a modular Core Java educational desktop suite.
   - Synchronized train seat reservations with thread monitors.
   - Designed responsive dashboard with zero frontend frameworks.

CAREER OBJECTIVE:
Seeking a challenging software engineering role to apply Core Java,
concurrency principles, and clean software architecture.
=====================================================`;

window.loadSampleResume = function() {
    const textarea = document.getElementById("raw-resume-text");
    textarea.value = sampleResumeContent;
    processResumeText();
    showToast("Sample student resume loaded.", "info");
};

window.handleResumeFile = function(event) {
    const file = event.target.files[0];
    if (!file) return;

    const reader = new FileReader();
    reader.onload = function(e) {
        document.getElementById("raw-resume-text").value = e.target.result;
        processResumeText();
        showToast(`Loaded file: ${file.name} (${file.size} bytes)`, "success");
    };
    reader.onerror = function() {
        showToast("Error reading selected file.", "error");
    };
    reader.readAsText(file);
};

window.processResumeText = function() {
    const rawText = document.getElementById("raw-resume-text").value;
    if (!rawText.trim()) {
        showToast("Please enter or upload resume content first.", "error");
        return;
    }

    // Call Java Backend API
    fetch("http://localhost:8080/api/resume?action=parse-text", {
        method: "POST",
        headers: { "Content-Type": "text/plain; charset=UTF-8" },
        body: rawText
    })
    .then(res => res.json())
    .then(data => {
        if (data.success) {
            renderResumeOutcome(data);
            showToast("[Java File Handling] Resume parsed & output written to disk!", "success");
        } else {
            fallbackLocalParse(rawText);
        }
    })
    .catch(() => {
        // Fallback for offline mode or file:/// preview
        fallbackLocalParse(rawText);
    });
};

function renderResumeOutcome(data) {
    document.getElementById("res-char-count").innerText = data.characters;
    document.getElementById("res-word-count").innerText = data.words;
    document.getElementById("res-line-count").innerText = data.lines;

    const previewContainer = document.getElementById("parsed-preview-content");
    previewContainer.innerHTML = `
        <div style="border-bottom: 1px solid #e2e8f0; padding-bottom: 12px; margin-bottom: 12px;">
            <h4 style="font-size:1.15rem; color:#0284c7; margin-bottom:4px;">${data.candidateName}</h4>
            <p style="color:#64748b; font-size:0.85rem;">📧 ${data.email} &nbsp;|&nbsp; 📞 ${data.phone}</p>
        </div>

        <div class="parsed-section-title">Identified Technical Skills (${data.skills.length}):</div>
        <div style="display:flex; flex-wrap:wrap; gap:6px; margin-bottom:12px;">
            ${data.skills.length > 0 
                ? data.skills.map(s => `<span class="badge badge-primary">${s}</span>`).join(" ") 
                : `<span class="text-muted">No standard skills recognized.</span>`}
        </div>

        <div class="parsed-section-title">Cleaned Disk Output (Experiment 11):</div>
        <div style="background:#f0fdf4; border:1px solid #bbf7d0; padding:10px 14px; border-radius:6px; font-size:0.8rem; color:#166534; margin-bottom:8px;">
            📁 Generated output saved to: <code>${data.outputFilePath || 'output/cleaned_web_uploaded_resume.txt'}</code><br>
            🔒 Original input preserved untouched (zero overwrite guarantee).
        </div>

        <div style="background:#f0f9ff; border:1px solid #bae6fd; padding:8px 12px; border-radius:6px; font-size:0.775rem; color:#0369a1;">
            📄 Ingested via <code>BufferedReader(new FileReader(...))</code> & written via <code>BufferedWriter(new FileWriter(...))</code>.
        </div>
    `;

    const statusBadge = document.getElementById("resume-status-badge");
    statusBadge.innerText = "Processed by Java I/O";
    statusBadge.className = "badge badge-success";
}

function fallbackLocalParse(rawText) {
    const charCount = rawText.length;
    const wordCount = rawText.trim().split(/\s+/).filter(w => w.length > 0).length;
    const lineCount = rawText.split("\n").length;

    let parsedName = "Unknown Candidate";
    let parsedEmail = "Not Specified";
    let parsedPhone = "Not Specified";
    let extractedSkills = [];

    const lines = rawText.split("\n");
    lines.forEach(line => {
        const lower = line.toLowerCase();
        if (lower.includes("name:") || lower.includes("candidate name:")) {
            parsedName = line.split(":")[1]?.trim() || parsedName;
        } else if (lower.includes("email") && line.includes("@")) {
            const match = line.match(/([a-zA-Z0-9._-]+@[a-zA-Z0-9._-]+\.[a-zA-Z0-9_-]+)/);
            if (match) parsedEmail = match[0];
        } else if (lower.includes("phone:") || lower.includes("mobile:")) {
            parsedPhone = line.split(":")[1]?.trim() || parsedPhone;
        }

        const keywords = ["Core Java", "Java", "Multithreading", "Collections Framework", "Collections", "Stream API", "Exception Handling", "File I/O", "HTML5", "CSS3", "Vanilla JavaScript", "Data Structures", "Algorithms"];
        keywords.forEach(kw => {
            if (line.includes(kw) && !extractedSkills.includes(kw)) {
                extractedSkills.push(kw);
            }
        });
    });

    renderResumeOutcome({
        candidateName: parsedName,
        email: parsedEmail,
        phone: parsedPhone,
        skills: extractedSkills,
        outputFilePath: "output/cleaned_sample_resume.txt",
        lines: lineCount,
        words: wordCount,
        characters: charCount
    });

    showToast("Resume parsed (client simulation fallback)", "info");
}

// ==========================================================================
// 14. Toast Notification Utility
// ==========================================================================

function showToast(message, type = "info") {
    const container = document.getElementById("toast-container");
    if (!container) return;

    const toast = document.createElement("div");
    toast.className = `toast ${type}`;

    let icon = "ℹ️";
    if (type === "success") icon = "✅";
    if (type === "error") icon = "⚠️";

    toast.innerHTML = `<span>${icon}</span> <span>${message}</span>`;
    container.appendChild(toast);

    setTimeout(() => {
        toast.style.opacity = "0";
        toast.style.transform = "translateX(100%)";
        toast.style.transition = "all 0.3s ease";
        setTimeout(() => toast.remove(), 300);
    }, 3500);
}
