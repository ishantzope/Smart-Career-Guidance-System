let currentQuestions = [];
let currentQuestionIndex = 0;
let questionTimingMap = {};
let selectedAnswers = {};
let activeTimer = null;
let otherSelections = {};

function signup(event) {
    event.preventDefault();
    const username = document.getElementById("name").value;
    const password = document.getElementById("password").value;

    // Strict Password Validation Requirements
    if (password.length > 15) {
        alert("Password must not exceed 15 characters.");
        return;
    }
    if (!password.includes("@")) {
        alert("Password must explicitly contain the '@' symbol.");
        return;
    }
    if (!/[A-Z]/.test(password)) {
        alert("Password must contain at least one Capital Letter.");
        return;
    }
    if (!/[!@#$%^&*(),.?":{}|<>]/.test(password)) {
        alert("Password must contain at least one special character.");
        return;
    }

    fetch('http://localhost:8085/api/auth/register', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ username: username, password: password })
    })
        .then(response => {
            if (response.ok) {
                alert("Signup Successful! Please Login.");
                window.location.href = "login.html";
            } else {
                alert("Username might already exist or signup failed.");
            }
        })
        .catch(error => console.error('Error:', error));
}

function login(event) {
    event.preventDefault();
    const user = document.getElementById("loginUser").value;
    const pass = document.getElementById("loginPass").value;

    // Allows Admin to seamlessly log in as a standard User
    if (user === 'admin' && pass === 'admin123') {
        localStorage.setItem("loggedInUser", "Administrator");
        window.location.href = "career_options.html";
        return;
    }

    fetch('http://localhost:8085/api/auth/login', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ username: user, password: pass })
    })
        .then(response => {
            if (response.ok) {
                localStorage.setItem("loggedInUser", user);
                window.location.href = "career_options.html";
            } else {
                alert("Invalid Login! Redirecting back to Sign Up.");
                window.location.href = "login.html";
            }
        })
        .catch(error => {
            console.error('Error:', error);
            alert("Server error during login.");
        });
}

function fetchQuestions() {
    let currentUser = localStorage.getItem("loggedInUser");
    // Silent check - if not found, we'll use "Guest" or handle it at submission

    fetch('http://localhost:8085/api/questions')
        .then(response => response.json())
        .then(data => {
            // Increase number of questions to 15 for a deeper dynamic experience
            data = data.slice(0, 15);
            currentQuestions = data;
            const container = document.getElementById('questionsContainer');
            container.innerHTML = '';

            if (data.length === 0) {
                document.getElementById('questionTracker').textContent = "No questions loaded in Database.";
                return;
            }

            data.forEach((q, index) => {
                const card = document.createElement('div');
                card.className = "question-card";
                card.id = `card_${index}`;

                const questionContent = document.createElement('div');
                questionContent.className = "question-content";

                if (q.imageUrl) {
                    card.classList.add('pictorial-mode');
                    const img = document.createElement('img');
                    img.src = q.imageUrl;
                    img.className = "question-image";
                    questionContent.appendChild(img);
                }

                const interactionArea = document.createElement('div');
                interactionArea.className = "interaction-area";

                const p = document.createElement('p');
                p.className = "question-text";
                p.textContent = q.text;
                interactionArea.appendChild(p);

                const optionsGrid = document.createElement('div');
                optionsGrid.className = "options-grid";

                const options = [
                    { text: q.optionA, category: q.categoryA },
                    { text: q.optionB, category: q.categoryB },
                    { text: q.optionC, category: q.categoryC },
                    { text: q.optionD, category: q.categoryD }
                ];

                options.forEach(opt => {
                    if (opt.text) {
                        const optCard = document.createElement('div');
                        optCard.className = "option-card";
                        optCard.innerHTML = `<span>${opt.text}</span>`;
                        optCard.onclick = () => selectOption(q.id, opt.category, optCard, optionsGrid);
                        optionsGrid.appendChild(optCard);
                    }
                });

                // Add "Other" option with dynamic input
                const otherCard = document.createElement('div');
                otherCard.className = "option-card other-option";
                otherCard.innerHTML = `<div style="display:flex; flex-direction:column; width:100%;">
                    <span>Write Your Own Response</span>
                    <input type="text" class="other-input" placeholder="Type your answer here..." onkeydown="if(event.key==='Enter'){event.preventDefault();navigateQuestion(1);}" style="display:none; margin-top:0.5rem; background:rgba(255,255,255,0.15); border:1px solid rgba(255,255,255,0.2); color:white; padding:8px; border-radius:8px; outline:none;" onclick="event.stopPropagation()">
                </div>`;
                otherCard.onclick = () => {
                    selectOtherOption(q.id, otherCard, optionsGrid);
                };
                optionsGrid.appendChild(otherCard);

                interactionArea.appendChild(optionsGrid);
                questionContent.appendChild(interactionArea);
                card.appendChild(questionContent);
                container.appendChild(card);
            });

            currentQuestionIndex = 0;
            updatePaginationUI();
        })
        .catch(error => {
            console.error('Error:', error);
            document.getElementById('questionTracker').textContent = "Server connection lost.";
        });
}

function selectOption(questionId, category, element, grid) {
    // Deselect others in this grid
    const allOptions = grid.querySelectorAll('.option-card');
    allOptions.forEach(opt => opt.classList.remove('selected'));

    // Select this one
    element.classList.add('selected');
    selectedAnswers[questionId] = category;

    // Auto-advance slightly after a small delay for better UX
    // Skip auto-advance for the last question to let user review
    const isLastQuestion = currentQuestionIndex === currentQuestions.length - 1;
    if (!isLastQuestion) {
        setTimeout(() => {
            navigateQuestion(1);
        }, 400);
    }
}

function selectOtherOption(questionId, element, grid) {
    const allOptions = grid.querySelectorAll('.option-card');
    allOptions.forEach(opt => {
        opt.classList.remove('selected');
        const input = opt.querySelector('.other-input');
        if (input) input.style.display = 'none';
    });

    element.classList.add('selected');
    const inputField = element.querySelector('.other-input');
    inputField.style.display = 'block';
    inputField.focus();

    selectedAnswers[questionId] = "Other";

    // For "Other", we don't auto-advance immediately to allow typing.
}

function updatePaginationUI() {
    // Clear any existing timer
    if (activeTimer) {
        clearInterval(activeTimer);
        activeTimer = null;
    }
    document.getElementById('timerDisplay').style.display = 'none';

    const allCards = document.querySelectorAll('.question-card');
    allCards.forEach(c => c.classList.remove('active'));

    const activeCard = document.getElementById(`card_${currentQuestionIndex}`);
    if (activeCard) {
        activeCard.classList.add('active');

        const currentQ = currentQuestions[currentQuestionIndex];

        // Timer Logic
        if (currentQ.timerSeconds && currentQ.timerSeconds > 0) {
            startQuestionTimer(currentQ.timerSeconds);
        }

        if (!questionTimingMap[currentQ.id]) {
            questionTimingMap[currentQ.id] = { startTime: Date.now(), totalTime: 0 };
        } else {
            questionTimingMap[currentQ.id].startTime = Date.now();
        }
    }

    const progress = ((currentQuestionIndex + 1) / currentQuestions.length) * 100;
    const progressText = Math.round(progress);
    if (progressText === 100) {
        document.getElementById('questionTracker').innerHTML = `Finalizing Profile: <span style="color: #10b981; font-weight: 900; margin-left: 8px;">100% Matrix Acquired</span>`;
    } else {
        document.getElementById('questionTracker').innerHTML = `Processing Career Vectors: <span style="color: #6366f1; font-weight: 900; margin-left: 8px;">${progressText}% Closer to Result</span>`;
    }
    document.getElementById('progressBar').style.width = `${progress}%`;

    const isLastQuestion = currentQuestionIndex === currentQuestions.length - 1;
    const customSection = document.getElementById('customInterestsSection');
    const qContainer = document.getElementById('questionsContainer');

    document.getElementById('prevBtn').style.display = currentQuestionIndex === 0 ? "none" : "block";

    if (isLastQuestion) {
        document.getElementById('nextBtn').textContent = "Complete Assessment";
        document.getElementById('nextBtn').style.display = "block";
        document.getElementById('nextBtn').style.background = "#10b981";
    } else {
        document.getElementById('nextBtn').textContent = "Next Question";
        document.getElementById('nextBtn').style.display = "block";
        document.getElementById('nextBtn').style.background = ""; // Reset to default
    }
    document.getElementById('submitBtn').style.display = 'none'; // Ensure submit button is hidden by default
}

function startQuestionTimer(seconds) {
    let timeLeft = seconds;
    const timerDisplay = document.getElementById('timerDisplay');
    timerDisplay.style.display = 'block';
    timerDisplay.textContent = `Time Left: ${timeLeft}s`;

    timerDisplay.style.color = "#fff";

    activeTimer = setInterval(() => {
        timeLeft--;
        timerDisplay.textContent = `Time Left: ${timeLeft}s`;

        if (timeLeft <= 5) {
            timerDisplay.style.color = "#ef4444"; // Warning red
        }

        if (timeLeft <= 0) {
            clearInterval(activeTimer);
            handleTimeout();
        }
    }, 1000);
}

function navigateQuestion(direction) {
    const currentQ = currentQuestions[currentQuestionIndex];
    const isLastQuestion = currentQuestionIndex === currentQuestions.length - 1;
    const isGoalVisible = document.getElementById('personalGoalSection').style.display === 'block';

    if (isGoalVisible && direction === -1) {
        // Go back from goal to question 34
        document.getElementById('personalGoalSection').style.display = 'none';
        document.getElementById('questionsContainer').style.display = 'block';
        document.getElementById('submitBtn').style.display = 'none';
        updatePaginationUI();
        return;
    }

    if (direction === 1) {
        // Validation: Must answer before proceeding
        if (!selectedAnswers[currentQ.id]) {
            alert("Please select an option before proceeding.");
            return;
        }

        // Dynamic Question Framing based on response
        const chosenCategory = selectedAnswers[currentQ.id];
        const nextIndex = currentQuestionIndex + 1;
        if (nextIndex < currentQuestions.length && chosenCategory && chosenCategory !== "Other") {
            const nextQ = currentQuestions[nextIndex];
            const nextCard = document.getElementById(`card_${nextIndex}`);
            if (nextCard) {
                const textElem = nextCard.querySelector('.question-text');
                if (textElem && !textElem.dataset.framed) {
                    if (nextIndex % 4 === 0) {
                        textElem.textContent = `To evaluate your boundaries outside of ${chosenCategory}, let's look at something else: ${nextQ.text}`;
                    } else {
                        textElem.textContent = `Building on your inclination towards ${chosenCategory}: ${nextQ.text}`;
                    }
                    textElem.dataset.framed = "true"; // Prevent reframing if navigating back and forth
                }
            }
        }

        // If user is on the last question and clicks button, show personal goal section
        if (isLastQuestion && document.getElementById('personalGoalSection').style.display === 'none') {
            document.getElementById('questionsContainer').style.display = 'none';
            document.getElementById('personalGoalSection').style.display = 'block';
            document.getElementById('questionTracker').textContent = "Final Step: Your Dream Path";
            document.getElementById('progressBar').style.width = "100%";
            document.getElementById('timerDisplay').style.display = 'none';

            // Hide next button, show submit button
            document.getElementById('nextBtn').style.display = 'none';
            document.getElementById('submitBtn').style.display = 'block';

            // Stop and save time for current question
            if (currentQ && questionTimingMap[currentQ.id] && questionTimingMap[currentQ.id].startTime) {
                questionTimingMap[currentQ.id].totalTime += (Date.now() - questionTimingMap[currentQ.id].startTime);
            }
            return;
        }
    }

    if (currentQuestionIndex + direction < 0 || currentQuestionIndex + direction >= currentQuestions.length) return;

    // Stop and save time for current question
    if (currentQ && questionTimingMap[currentQ.id] && questionTimingMap[currentQ.id].startTime) {
        questionTimingMap[currentQ.id].totalTime += (Date.now() - questionTimingMap[currentQ.id].startTime);
    }

    // Checkpoint popup completely removed as requested natively.

    currentQuestionIndex += direction;
    updatePaginationUI();
}

function submitDynamicAnswers(event) {
    event.preventDefault();

    // Redundant timing logic removed as timing is handled in navigateQuestion
    document.getElementById('submitBtn').textContent = "Analyzing AI Profile...";
    document.getElementById('submitBtn').disabled = true;

    const currentUser = localStorage.getItem("loggedInUser") || "Guest";
    const customInterests = sessionStorage.getItem("userProfileContext") || "N/A";
    const mappedPayload = {};

    currentQuestions.forEach((q, index) => {
        const timeObj = questionTimingMap[q.id];
        const timeTaken = timeObj ? timeObj.totalTime : 0;

        // Find custom text for "Other"
        let otherText = "";
        const card = document.getElementById(`card_${index}`);
        if (card) {
            const input = card.querySelector('.other-input');
            if (input && input.style.display !== 'none') {
                otherText = input.value;
            }
        }

        mappedPayload[q.id] = {
            answer: selectedAnswers[q.id] || "Timed Out / No Selection",
            timeTakenMs: timeTaken,
            customOtherInput: otherText
        };
    });

    const payload = {
        username: currentUser,
        advancedAnswers: mappedPayload,
        customInterests: customInterests,
        personalCareerGoal: document.getElementById('personalCareerGoal').value
    };
    console.log("Submitting AI Profile Payload:", payload);

    fetch('http://localhost:8085/api/answers/submit-advanced', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload)
    })
        .then(async response => {
            if (!response.ok) {
                const errorText = await response.text();
                throw new Error(`Server returned status ${response.status}: ${errorText || 'No detail provided'}`);
            }
            return response.json();
        })
        .then(data => {
            sessionStorage.setItem("aiRecommendation", data.recommendedCareer);
            window.location.href = "result.html";
        })
        .catch(error => {
            console.error('Submission Error:', error);
            alert(`Error: ${error.message}\n\nPlease check if the server is running and compiled correctly.`);
            document.getElementById('submitBtn').textContent = "Complete Assessment";
            document.getElementById('submitBtn').disabled = false;
        });
}
