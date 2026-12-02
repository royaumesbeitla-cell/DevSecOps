# Devsecops-Project (Hazem Nsibi)

A **product inventory** web app (Java 21 + Spring Boot) delivered by a DevSecOps CI/CD pipeline:
Gitleaks, **Hadolint**, Maven, SonarCloud, Docker, Trivy, **OWASP ZAP**, Docker Hub,
monitored with Prometheus and Grafana. The full explanation is in `docs/DevSecOps-Project-Hazem-Nsibi.pdf`.

## Project structure

```
.github/workflows/ci.yml     the whole CI/CD pipeline (one job: build-and-deploy)
dockerfile                   how the Docker image is built
pom.xml                      Maven project (dependencies)
src/main/java/...            the application (5 small Java files)
src/main/resources/          application.properties + web page (static/)
monitoring/                  docker-compose.yml (Prometheus + Grafana) + prometheus.yml
.zap/rules.tsv               OWASP ZAP settings
docs/                        project report (PDF)
```

## Run it

```powershell
docker build -t inventory -f dockerfile .
docker run -d --name inventory -p 8080:8080 inventory
cd monitoring
docker compose up -d
```

| Service | URL |
|---|---|
| App | http://localhost:8080 |
| Prometheus | http://localhost:9090 |
| Grafana | http://localhost:3001 (admin / admin, then choose a new password) |

## GitHub secrets for the pipeline

| Secret | Value |
|---|---|
| `SONAR_TOKEN` | SonarCloud → My Account → Security → Generate token |
| `SONAR_ORGANIZATION` | SonarCloud organization key |
| `SONAR_PROJECT_KEY` | SonarCloud project key |
| `DOCKERHUB_USERNAME` | Docker Hub username |
| `DOCKERHUB_TOKEN` | Docker Hub access token (Read & Write) |
