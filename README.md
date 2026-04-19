## Production-Ready Java Backend Bundle : https://tobiweissmann.gumroad.com/l/zoisp
# GKE Spring Boot CRUD App

A ready-to-run Java 21 Spring Boot CRUD application designed for deployment to **Google Kubernetes Engine (GKE)** with **Helm** and **GitHub Actions**.

## What is included

- Spring Boot 4 REST API
- CRUD endpoints for `Book`
- H2 database for quick demo usage
- Actuator health endpoints for Kubernetes probes
- Dockerfile for container builds
- Helm chart for Kubernetes deployment
- GitHub Actions workflow for build, push, and deploy to GKE

## Tech stack

- Java 21
- Spring Boot 4
- Spring Web
- Spring Data JPA
- Spring Validation
- Spring Boot Actuator
- H2 Database
- Helm
- GitHub Actions
- Google Kubernetes Engine

## Project structure

```text
.
├── .github/workflows/ci-cd-gke.yaml
├── Dockerfile
├── helm/book-crud-app
├── pom.xml
├── src/main/java/com/example/bookapi
└── src/main/resources/application.yaml
```

## API endpoints

Base path: `/api/books`

- `GET /api/books` - list all books
- `GET /api/books/{id}` - get a single book
- `POST /api/books` - create a book
- `PUT /api/books/{id}` - update a book
- `DELETE /api/books/{id}` - delete a book

### Sample create payload

```json
{
  "title": "Designing Data-Intensive Applications",
  "author": "Martin Kleppmann",
  "isbn": "9781449373320",
  "publishedDate": "2017-03-16",
  "price": 49.99
}
```

## Run locally

```bash
mvn spring-boot:run
```

The API starts on `http://localhost:8080`.

Useful endpoints:

- `http://localhost:8080/api/books`
- `http://localhost:8080/actuator/health`
- `http://localhost:8080/h2-console`

## Build jar

```bash
mvn clean package
```

## Build Docker image locally

```bash
docker build -t gke-springboot-crud-app:local .
```

## Run Docker image locally

```bash
docker run -p 8080:8080 gke-springboot-crud-app:local
```

## Helm chart

Chart path:

```bash
helm/book-crud-app
```

Install locally against a cluster:

```bash
helm upgrade --install book-crud-app ./helm/book-crud-app   --namespace demo   --create-namespace   --set image.repository=YOUR_IMAGE_REPOSITORY   --set image.tag=YOUR_IMAGE_TAG
```

## GitHub Actions pipeline

Workflow file:

```text
.github/workflows/ci-cd-gke.yaml
```

The workflow does the following:

1. Checks out the code
2. Sets up Java 21
3. Runs `mvn clean verify`
4. Authenticates to Google Cloud
5. Builds and pushes the Docker image to Artifact Registry
6. Fetches GKE credentials
7. Deploys the app with Helm

## Required GitHub repository secrets

Create these repository **Secrets**:

- `GCP_WORKLOAD_IDENTITY_PROVIDER`
- `GCP_SERVICE_ACCOUNT`

## Required GitHub repository variables

Create these repository **Variables**:

- `GCP_PROJECT_ID`
- `GAR_LOCATION` (example: `europe-west3`)
- `GAR_REPOSITORY` (example: `backend-images`)
- `GKE_CLUSTER`
- `GKE_LOCATION`
- `K8S_NAMESPACE` (example: `demo`)
- `HELM_RELEASE_NAME` (example: `book-crud-app`)
- `IMAGE_NAME` (example: `gke-springboot-crud-app`)

## Recommended GCP setup

- Create a GKE cluster
- Create an Artifact Registry Docker repository
- Configure GitHub Actions authentication with Workload Identity Federation
- Grant the deployment service account access to Artifact Registry and GKE

## Notes

- This project uses **H2** for demo simplicity. For production, switch to PostgreSQL or Cloud SQL.
- The Helm chart exposes the service as a `LoadBalancer` by default for easy testing on GKE.
- Health probes target Spring Boot Actuator endpoints.
