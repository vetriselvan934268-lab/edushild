# EduShield AI

EduShield AI is a Spring Boot and Thymeleaf student-support dashboard inspired by the supplied design reference. It includes a student list, a risk overview, filtering, and a form for adding student records.

## Run locally

Requirements: Java 17 or newer and Maven 3.6.3 or newer.

```powershell
mvn spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080). Student records are held in memory and the sample roster is restored whenever the application restarts.

## Deploy on Render

1. Push this project, including the `Dockerfile`, to a GitHub repository such as `edushild_ai`.
2. In Render, choose **New → Web Service**, connect that GitHub repository, and select the branch to deploy.
3. Choose **Docker** as the runtime and create the service. No secrets or environment variables are required for this demo.
4. When the deployment finishes, open the `onrender.com` URL shown on the Render service page.

The app listens on Render's assigned `PORT`. The Docker image builds the app with Java 17 and Maven. The in-memory student list resets when the service restarts or redeploys.

## Risk estimate

The current implementation is an explainable baseline, not a trained machine-learning model. Its score is:

```text
(100 - attendance %) × 0.40
+ (100 - average marks %) × 0.40
+ (100 - assignment completion %) × 0.20
```

Scores from 0–34 are Low, 35–59 are Medium, and 60–100 are High. Each row shows the contributing warning signals and a suggested supportive check-in. The estimate is intended to help educators decide where to have a conversation; it is not a diagnosis or a final decision about a student.

The roster currently uses fictional sample data. Replace it with consented, appropriately protected institutional data and validate the model against outcomes before using it in real student-support decisions.
