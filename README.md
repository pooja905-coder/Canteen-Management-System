# Canteen Management System
Java 17, Spring Boot, Thymeleaf, Bootstrap, JPA, Neon PostgreSQL, Docker, Render.

**Admin login:** the `ADMIN_EMAIL` and `ADMIN_PASSWORD` you set (read only when the first admin is created).
Students register from the login page. Tables, categories and 12 sample items are created on first start.

## 1. Open in IntelliJ IDEA
1. Extract the ZIP. Choose **File > Open** and select the folder containing `pom.xml`.
2. Set **File > Project Structure > SDK** to JDK 17, then let Maven download dependencies.
3. Enable annotation processing if asked (the project uses Lombok).

## 2. Create a Neon database
Sign up at https://neon.com, create a project (pick a region near you, such as Singapore), then press **Connect** to see the host, database, user and password.

## 3. Connect Neon to Spring Boot
Copy `.env.example` to `.env` and fill it in. Neon shows a URL like
`postgresql://USER:PASSWORD@HOST/neondb?sslmode=require`. Split it:

    DB_URL=jdbc:postgresql://HOST/neondb?sslmode=require
    DB_USERNAME=USER
    DB_PASSWORD=PASSWORD

Do not put the user or password inside `DB_URL`, and do not use quotes. Never commit `.env`.

## 4. Run and test locally
Run `CanteenApplication` in IntelliJ (working directory = project folder), or `mvn spring-boot:run` if Maven is installed.
Open http://localhost:8080. Then follow the test cases in `docs/PROJECT_REPORT.md`.

## 5. Docker
Install Docker Desktop (https://docker.com), start it, then in the project folder:

    docker build -t canteen .
    docker run --rm -p 8080:8080 --env-file .env canteen

## 6. Upload to GitHub
Create an empty repository on GitHub, then:

    git init
    git add .
    git commit -m "Canteen Management System"
    git branch -M main
    git remote add origin https://github.com/YOUR-NAME/canteen-management-system.git
    git push -u origin main

Check that `.env` is not listed on GitHub.

## 7. Deploy on Render
1. Sign in at https://render.com with GitHub.
2. **New > Web Service**, choose the repository, set Language to **Docker**, pick the Free plan.
   (Or **New > Blueprint** to use `render.yaml`.)
3. Add the variables below, then deploy and watch the logs for `Started CanteenApplication`.

## 8. Environment variables
| Name | Value |
|---|---|
| DB_URL | `jdbc:postgresql://HOST/neondb?sslmode=require` |
| DB_USERNAME | Neon user |
| DB_PASSWORD | Neon password |
| ADMIN_EMAIL | admin login email |
| ADMIN_PASSWORD | strong password, 6+ characters |

Render sets `PORT` itself.

## 9. Open the live site
Use the `https://your-service-name.onrender.com` link at the top of the Render service page.
A free service sleeps when idle, so the first visit can take about a minute. Open it before your viva.

## 10. Common errors
| Error | Fix |
|---|---|
| `Could not resolve placeholder 'DB_URL'` | `.env` is missing, or the working directory is wrong. On Render, add the variables. |
| `password authentication failed` | Copy the user and password again from Neon. |
| `Driver ... claims to not accept jdbcUrl` | `DB_URL` must start with `jdbc:postgresql://`. |
| Connection timeout | Check the host and `sslmode=require`; some college networks block port 5432. |
| `Port 8080 already in use` | Add `PORT=8081` to `.env`. |
| `cannot find symbol getName()` | Install/enable Lombok and annotation processing. |
| Docker daemon not running | Start Docker Desktop. |
| 403 after submitting a form | The session expired. Reload and log in again. |
| Admin password change ignored | The admin already exists in the database. |
