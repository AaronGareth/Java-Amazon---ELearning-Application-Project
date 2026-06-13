# E-Learning Platform API 🎓

![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-green?style=flat-square)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=flat-square)
![JWT](https://img.shields.io/badge/Auth-JWT%200.11.5-yellow?style=flat-square)
![OpenAI](https://img.shields.io/badge/AI-OpenAI%20GPT--4o-412991?style=flat-square)
![Spring AI](https://img.shields.io/badge/Spring%20AI-1.0.0--M6-6DB33F?style=flat-square)
![Status](https://img.shields.io/badge/Status-Complete-brightgreen?style=flat-square)

---

## Description

A fully-featured REST API backend for an e-learning platform built with Java and Spring Boot. The platform supports three user roles — **Student**, **Instructor**, and **Admin** — each with distinct permissions and capabilities.

**Students** browse and enroll in courses, track their progress, take quizzes, and earn certificates upon completion. **Instructors** create and manage their own courses and quizzes. **Admins** oversee the entire platform, managing users, content, and issuing or revoking certificates.

The application also integrates **OpenAI GPT-4o via Spring AI** for course recommendations, quiz generation, and an AI study assistant — all secured by role-based authorization.

Core practices demonstrated: JPA Joined Table inheritance, JWT Bearer authentication, role-based Spring Security, server-side Bean Validation, environment variable-based secret management, and a clean Controller → Service → Repository architecture.

---

## Architecture & Class Diagram

The full project architecture diagram is available as a draw.io file:
📁 `docs/elearning-platform-flowchart.drawio`

To open: import into [app.diagrams.net](https://app.diagrams.net) or the draw.io desktop app.

| Layer | Colour | Contents |
|---|---|---|
| Security | Purple | JwtAuthFilter, JwtUtil, CustomUserDetailsService, SecurityConfig |
| Controller | Green | AuthController, CourseController, EnrollmentController, QuizController, CertificateController, AiController |
| Service | Blue | AuthService, CourseService, EnrollmentService, QuizService, CertificateService, AiService |
| Repository | Red | UserRepo, CourseRepo, EnrollmentRepo, QuizRepo, CertificateRepo |
| Models | Orange / Purple | User → Student/Instructor/Admin · Course → VideoCourse/TextCourse · Enrollment · Quiz · Certificate |
| AI / External | Yellow | Spring AI ChatClient → OpenAI GPT-4o |

### Inheritance Strategy

```
User (abstract)                         Course (abstract)
@Inheritance(JOINED)                    @Inheritance(JOINED)
├── Student      → table: students      ├── VideoCourse  → table: video_courses
├── Instructor   → table: instructors   └── TextCourse   → table: text_courses
└── Admin        → table: admins
```

**Why Joined Table?** Each subclass has distinct fields. Joined Table keeps the schema fully normalised — no nullable columns, each subclass gets its own table linked by a foreign key. Single Table would create many nullable columns per row; Table Per Class would duplicate parent fields in every table.

### Entity Relationships

```
Student    ──enrolls──► Enrollment  ◄── Course
Student    ──earns────► Certificate ◄── Course
Course     ──has──────► Quiz
Instructor ──teaches──► Course
```

---

## Setup

### Prerequisites
- Java 17
- Maven 3.8+
- MySQL 8.0
- Postman (for testing)
- OpenAI API key — get one at [platform.openai.com](https://platform.openai.com)
- IntelliJ IDEA (recommended)

### Installation

**1. Clone the repo**
```bash
git clone https://github.com/yourusername/ELearningPlatformApplication.git
cd ELearningPlatformApplication
```

**2. Create the MySQL database**
```sql
CREATE DATABASE elearning_db;
```

**3. Set up application.properties**

Copy the example file and fill in your real values:
```bash
cp src/main/resources/application.properties.example src/main/resources/application.properties
```

Then edit `application.properties`:
```properties
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
jwt.secret=YourSecretKeyMustBeAtLeast32CharactersLong!
spring.ai.openai.api-key=YOUR_OPENAI_API_KEY
```

**4. Set Environment Variables in IntelliJ (recommended)**

Instead of hardcoding secrets, use IntelliJ Run Configurations:

- Click the dropdown next to ▶ → **Edit Configurations**
- Click **Modify options** → **Environment variables**
- Add the following:

| Variable | Value |
|---|---|
| `DB_USERNAME` | `root` |
| `DB_PASSWORD` | `your_mysql_password` |
| `JWT_SECRET` | `YourSecretKeyMustBeAtLeast32CharactersLong!` |
| `OPENAI_API_KEY` | `sk-your-openai-key` |

**5. Run the application**
```bash
mvn spring-boot:run
```
Or click the green ▶ button in IntelliJ next to `ELearningPlatformApplication.java`.

The API starts at `http://localhost:8080`. Tables are created automatically on first run via `ddl-auto=update`.

**6. Import the Postman collection**

Open Postman → Import → select `docs/ELearning-Platform.postman_collection.json`.
The Login request auto-saves the JWT to `{{token}}` for all subsequent requests.

---

## Technologies Used

| Technology | Version | Purpose |
|---|---|---|
| Java | 17 | Core language |
| Spring Boot | 3.2.5 | Application framework |
| Spring Security | 6.x | Authentication & authorization |
| Spring Data JPA | 3.x | ORM & database abstraction |
| Hibernate | 6.x | JPA implementation |
| MySQL | 8.0 | Relational database |
| jjwt-api / jjwt-impl / jjwt-jackson | 0.11.5 | JWT token generation & validation |
| Lombok | latest | Boilerplate reduction |
| Bean Validation | 3.x | Server-side input validation |
| Maven | 3.8+ | Build & dependency management |
| Spring AI | 1.0.0-M6 | AI integration framework (ChatClient) |
| OpenAI GPT-4o | latest | AI model — recommendations, quiz gen, study assistant |

---

## Controllers and Routes

### Authentication — `/api/auth` (public)

| Method | Route | Body | Description |
|---|---|---|---|
| POST | `/api/auth/register` | `{name, email, password, role}` | Register as STUDENT, INSTRUCTOR, or ADMIN |
| POST | `/api/auth/login` | `{email, password}` | Login and receive JWT Bearer token |

### Courses — `/api/courses`

| Method | Route | Auth | Description |
|---|---|---|---|
| GET | `/api/courses` | Public | Get all courses |
| GET | `/api/courses/{id}` | Public | Get one course by ID |
| POST | `/api/courses` | INSTRUCTOR | Create a course |
| PUT | `/api/courses/{id}` | INSTRUCTOR | Update a course |
| DELETE | `/api/courses/{id}` | ADMIN | Delete a course |

### Enrollments — `/api/enrollments`

| Method | Route | Auth | Description |
|---|---|---|---|
| POST | `/api/enrollments` | STUDENT | Enroll in a course |
| GET | `/api/enrollments/my` | STUDENT | View my enrollments |
| PUT | `/api/enrollments/{id}/progress` | STUDENT | Update progress (0–100%) |
| DELETE | `/api/enrollments/{id}` | STUDENT / ADMIN | Unenroll from course |

### Quizzes — `/api/quizzes`

| Method | Route | Auth | Description |
|---|---|---|---|
| GET | `/api/quizzes/course/{courseId}` | Authenticated | Get all quizzes for a course |
| GET | `/api/quizzes/{id}` | Authenticated | Get quiz by ID |
| POST | `/api/quizzes` | INSTRUCTOR | Create a quiz |
| PUT | `/api/quizzes/{id}` | INSTRUCTOR / ADMIN | Update a quiz |
| DELETE | `/api/quizzes/{id}` | ADMIN | Delete a quiz |

### Certificates — `/api/certificates`

| Method | Route | Auth | Description |
|---|---|---|---|
| GET | `/api/certificates/my` | STUDENT | View my earned certificates |
| GET | `/api/certificates/{id}` | Authenticated | Get certificate by ID |
| GET | `/api/certificates/verify/{code}` | Public | Verify certificate by unique code |
| POST | `/api/certificates/generate` | ADMIN | Issue certificate (requires 100% progress) |
| DELETE | `/api/certificates/{id}` | ADMIN | Revoke a certificate |

### AI Features — `/api/ai` ⭐ Bonus

Powered by **Spring AI + OpenAI GPT-4o**. Requires `OPENAI_API_KEY` environment variable.

| Method | Route | Auth | Description |
|---|---|---|---|
| POST | `/api/ai/recommend` | STUDENT | Get 3 personalised course recommendations |
| POST | `/api/ai/generate-quiz` | INSTRUCTOR / ADMIN | Auto-generate multiple-choice quiz questions |
| POST | `/api/ai/study-assistant` | STUDENT | Ask GPT-4o a question about a course |

**Course Recommendation** — GPT-4o receives the full course catalogue + student enrollments + optional learning goal, and returns 3 tailored recommendations with explanations.

**Quiz Generator** — GPT-4o generates structured multiple-choice questions from a course title and description. Supports easy / medium / hard difficulty and 1–10 questions per request.

**Study Assistant** — GPT-4o answers the student's question in the context of a specific enrolled course. Off-topic questions are redirected back to course material.

---

## Project Structure

```
src/main/java/com/ironhacklab13/ElearningPlatformApplication/
├── ELearningPlatformApplication.java
├── config/
│   └── SecurityConfig.java              # JWT filter chain + role-based route rules
├── controller/
│   ├── AuthController.java
│   ├── CourseController.java
│   ├── EnrollmentController.java
│   ├── QuizController.java
│   ├── CertificateController.java
│   └── AiController.java
├── dto/
│   ├── request/   RegisterRequest · LoginRequest
│   │              CourseRecommendationRequest · QuizGenerationRequest · StudyAssistantRequest
│   └── response/  AuthResponse · AiResponse
├── exception/
│   ├── GlobalExceptionHandler.java      # @RestControllerAdvice — 404 · 409 · 400
│   └── ResourceNotFoundException.java
├── model/
│   ├── enums/     Role.java
│   ├── User.java (abstract, JOINED)
│   ├── Student.java · Instructor.java · Admin.java
│   ├── Course.java (abstract, JOINED)
│   ├── VideoCourse.java · TextCourse.java
│   └── Enrollment.java · Quiz.java · Certificate.java
├── repository/
│   └── UserRepository · CourseRepository · EnrollmentRepository
│       QuizRepository · CertificateRepository
├── security/
│   ├── JwtUtil.java
│   ├── JwtAuthFilter.java
│   └── CustomUserDetailsService.java
└── service/
    ├── AuthService · CourseService · EnrollmentService
    ├── QuizService · CertificateService · AiService
    └── impl/  (one implementation per interface)

src/main/resources/
├── application.properties           # ← gitignored (contains secrets)
└── application.properties.example  # ← committed (safe template)
```

---

## Security

This project follows security best practices:

- **JWT Bearer Authentication** — stateless, token-based auth on all protected routes
- **Role-based Authorization** — `@PreAuthorize` guards on every controller method
- **BCrypt Password Hashing** — passwords never stored in plain text
- **Environment Variables** — database credentials and API keys stored as env vars, never hardcoded
- **application.properties gitignored** — secrets never committed to version control

---

## Extra Links

- **Trello Board**: [Project Board](https://trello.com/invite/b/6a11a5fa2717f5e30605c28d/ATTI0a2bbeee1a4fd7f2977e976370b674ea63AF1321/java-backend-ironhack-project-e-learning-platform-application)
- **Presentation Slides**: [Google Slides](https://docs.google.com/presentation/d/19Szvnr0bv8s4FaiKXupupYQRlWxfeuqgLvN5rghm16g/edit?usp=sharing)
- **GitHub Repo**: [github.com/AaronGareth/ELearningPlatformApplication](https://github.com/AaronGareth/Java-Amazon---ELearning-Application-Project)

---

## Future Work

- Email notifications on enrollment and certificate issuance
- Stripe payment integration for paid courses
- Course ratings and review system
- Per-video progress tracking with video streaming support
- Student analytics dashboard
- Pagination and search filtering on course listings
- Docker containerisation for easy deployment

---

## Resources

- [Spring Boot Documentation](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Spring Security Reference](https://docs.spring.io/spring-security/reference/)
- [Spring AI Documentation](https://docs.spring.io/spring-ai/reference/)
- [OpenAI API Reference](https://platform.openai.com/docs/api-reference)
- [jjwt GitHub](https://github.com/jwtk/jjwt)
- [Baeldung — Spring Data JPA](https://www.baeldung.com/the-persistence-layer-with-spring-data-jpa)
- [JPA Inheritance Strategies](https://www.baeldung.com/hibernate-inheritance)
- [gitignore.io](https://www.toptal.com/developers/gitignore)

---

## Team Members

- **Aaron** — Backend Developer (Solo Project)

---

*Ironhack Backend Development Bootcamp — Final Project*
