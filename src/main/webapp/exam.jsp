
<%@ page import="java.util.List" %>
<%@ page import="com.exam.model.Question" %>
<%@ page import="com.exam.model.Student" %>
<%@ page import="com.exam.model.Exam" %>
<%
    Student student = (Student) session.getAttribute("student");

    if (student == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    List<Question> questions =
            (List<Question>) request.getAttribute("questions");

    Exam exam = (Exam) request.getAttribute("exam");
    Integer examId = (Integer) request.getAttribute("examId");

    if (exam == null || examId == null) {
        response.sendRedirect("exams");
        return;
    }

    String timerKey = "examStart_" + student.getStudentId()
            + "_" + examId;

    Long startTime = (Long) session.getAttribute(timerKey);

    if (startTime == null) {
        response.sendRedirect("exams");
        return;
    }

    long durationMillis = exam.getDuration() * 60L * 1000L;
    long elapsedMillis = System.currentTimeMillis() - startTime;
    long remainingSeconds = Math.max(
            0, (durationMillis - elapsedMillis) / 1000L);

    int totalQuestions = (questions == null) ? 0 : questions.size();
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Online Examination</title>
    <link rel="stylesheet" href="css/style.css">

    <style>
        .timer-box {
            background: #54243B;
            color: #F8F3EA;
            padding: 15px 25px;
            border-radius: 10px;
            text-align: center;
            font-size: 22px;
            font-weight: bold;
            margin-bottom: 25px;
        }

        .timer-warning {
            color: #ffcc00;
        }

        .exam-heading {
            display: flex;
            justify-content: space-between;
            align-items: center;
            flex-wrap: wrap;
            gap: 15px;
        }

        /* Confirmation modal */

        .modal-overlay {
            display: none;
            position: fixed;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background: rgba(0, 0, 0, 0.65);
            justify-content: center;
            align-items: center;
            z-index: 1000;
        }

        .modal-box {
            background: #F8F3EA;
            width: 90%;
            max-width: 430px;
            padding: 30px;
            border-radius: 14px;
            text-align: center;
            box-shadow: 0 5px 25px rgba(0,0,0,0.3);
        }

        .modal-box h2 {
            color: #54243B;
            margin-bottom: 20px;
        }

        .summary-container {
            display: flex;
            gap: 12px;
            margin: 20px 0;
        }

        .summary-item {
            flex: 1;
            background: white;
            padding: 18px 10px;
            border-radius: 10px;
        }

        .summary-item h3 {
            color: #54243B;
            font-size: 25px;
            margin: 5px 0;
        }

        .summary-item p {
            font-size: 13px;
            color: #666;
            margin: 0;
        }

        .modal-buttons {
            display: flex;
            justify-content: center;
            gap: 12px;
            margin-top: 25px;
        }

        .cancel-btn {
            background: #777;
            color: white;
            border: none;
            padding: 12px 20px;
            border-radius: 6px;
            cursor: pointer;
        }

        .confirm-btn {
            background: #54243B;
            color: white;
            border: none;
            padding: 12px 20px;
            border-radius: 6px;
            cursor: pointer;
        }
    </style>
</head>

<body>

<nav class="navbar">
    <h2>Online Examination System</h2>
    <a href="logout">Logout</a>
</nav>

<div class="container">

    <div class="exam-heading">
        <h1><%= exam.getExamName() %></h1>

        <div class="timer-box">
            Time Remaining:
            <span id="timer">Loading...</span>
        </div>
    </div>

    <form action="results" method="post" id="examForm">

        <input type="hidden" name="examId"
               value="<%= examId %>">

        <%
            if (questions != null && !questions.isEmpty()) {
                int questionNumber = 1;

                for (Question question : questions) {
        %>

        <div class="question-card">
            <h3>
                Q<%= questionNumber++ %>.
                <%= question.getQuestionText() %>
            </h3>

            <label class="option">
                <input type="radio"
                       name="answer_<%= question.getQuestionId() %>"
                       value="A">
                <%= question.getOptionA() %>
            </label>

            <label class="option">
                <input type="radio"
                       name="answer_<%= question.getQuestionId() %>"
                       value="B">
                <%= question.getOptionB() %>
            </label>

            <label class="option">
                <input type="radio"
                       name="answer_<%= question.getQuestionId() %>"
                       value="C">
                <%= question.getOptionC() %>
            </label>

            <label class="option">
                <input type="radio"
                       name="answer_<%= question.getQuestionId() %>"
                       value="D">
                <%= question.getOptionD() %>
            </label>
        </div>

        <%
                }
            }
        %>

        <button type="submit" class="btn-primary"
                id="submitButton">
            Submit Examination
        </button>

    </form>
</div>

<!-- Submission Confirmation Modal -->

<div class="modal-overlay" id="confirmationModal">

    <div class="modal-box">

        <h2>Confirm Exam Submission</h2>

        <p>Please review your examination summary.</p>

        <div class="summary-container">

            <div class="summary-item">
                <h3 id="activeTime">00:00</h3>
                <p>Active Answering Time</p>
            </div>

            <div class="summary-item">
                <h3>
                    <span id="attemptedCount">0</span> /
                    <span id="totalCount"><%= totalQuestions %></span>
                </h3>
                <p>Questions Attempted</p>
            </div>

        </div>

        <p>Are you sure you want to submit your examination?</p>

        <div class="modal-buttons">

            <button type="button" class="cancel-btn"
                    id="cancelButton">
                Cancel
            </button>

            <button type="button" class="confirm-btn"
                    id="confirmButton">
                Confirm Submit
            </button>

        </div>

    </div>
</div>

<script>
    let remainingSeconds = <%= remainingSeconds %>;

    const timerElement = document.getElementById("timer");
    const examForm = document.getElementById("examForm");
    const submitButton = document.getElementById("submitButton");

    const modal = document.getElementById("confirmationModal");
    const cancelButton = document.getElementById("cancelButton");
    const confirmButton = document.getElementById("confirmButton");

    const startTime = <%= startTime %>;

    let submitted = false;
    let modalOpen = false;

    function formatTime(seconds) {
        let minutes = Math.floor(seconds / 60);
        let remaining = seconds % 60;

        return String(minutes).padStart(2, '0') + ":" +
               String(remaining).padStart(2, '0');
    }

    function getAttemptedCount() {
        const questions = document.querySelectorAll(".question-card");
        let attempted = 0;

        questions.forEach(function(question) {
            if (question.querySelector('input[type="radio"]:checked')) {
                attempted++;
            }
        });

        return attempted;
    }

    function showConfirmation() {
        const activeSeconds = Math.floor(
            (Date.now() - startTime) / 1000
        );

        document.getElementById("activeTime").textContent =
            formatTime(activeSeconds);

        document.getElementById("attemptedCount").textContent =
            getAttemptedCount();

        modal.style.display = "flex";
        modalOpen = true;
    }

    function updateTimer() {
        if (submitted) {
            return;
        }

        timerElement.textContent = formatTime(remainingSeconds);

        if (remainingSeconds <= 60) {
            timerElement.classList.add("timer-warning");
        }

        if (remainingSeconds <= 0) {
            submitted = true;
            submitButton.disabled = true;

            alert("Time is over! Your examination will be submitted.");

            examForm.submit();
            return;
        }

        remainingSeconds--;
    }

    examForm.addEventListener("submit", function(event) {
        if (submitted) {
            event.preventDefault();
            return;
        }

        event.preventDefault();

        if (!modalOpen) {
            showConfirmation();
        }
    });

    cancelButton.addEventListener("click", function() {
        modal.style.display = "none";
        modalOpen = false;
    });

    confirmButton.addEventListener("click", function() {
        if (submitted) {
            return;
        }

        submitted = true;
        submitButton.disabled = true;
        confirmButton.disabled = true;

        examForm.submit();
    });

    updateTimer();
    setInterval(updateTimer, 1000);
</script>

</body>
</html>
