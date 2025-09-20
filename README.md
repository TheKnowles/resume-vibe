# Resume Builder Application

A full-stack web application for creating and managing resumes with PDF and DOCX export functionality.

## Features

- Create, edit, and delete resumes
- Store personal information, work experience, education, and skills
- Generate PDF and DOCX documents
- Responsive web interface built with Vue.js
- RESTful API with Spring Boot
- Embedded MariaDB4j database

## Tech Stack

### Backend
- Spring Boot 3.2.0
- Spring Data JPA
- MariaDB4j (embedded database)
- iText7 (PDF generation)
- Apache POI (DOCX generation)

### Frontend
- Vue.js 3
- Vue Router
- Axios (API client)
- Bootstrap 5

## Project Structure

```
resume-app/
├── backend/
│   ├── src/main/java/com/resume/backend/
│   │   ├── config/          # Database configuration
│   │   ├── controller/      # REST controllers
│   │   ├── entity/          # JPA entities
│   │   ├── repository/      # Data repositories
│   │   └── service/         # Business logic
│   └── pom.xml
└── frontend/
    ├── src/
    │   ├── components/      # Vue components
    │   ├── views/          # Vue pages
    │   ├── services/       # API services
    │   └── router/         # Routing configuration
    └── package.json
```

## Getting Started

### Backend Setup

1. Navigate to the backend directory:
   ```bash
   cd resume-app/backend
   ```

2. Run the Spring Boot application:
   ```bash
   mvn spring-boot:run
   ```

   The backend will start on `http://localhost:8080`

### Frontend Setup

1. Navigate to the frontend directory:
   ```bash
   cd resume-app/frontend
   ```

2. Install dependencies:
   ```bash
   npm install
   ```

3. Start the development server:
   ```bash
   npm run serve
   ```

   The frontend will start on `http://localhost:3000`

## API Endpoints

### Resume Operations
- `GET /api/resumes` - Get all resumes
- `GET /api/resumes/{id}` - Get resume by ID
- `POST /api/resumes` - Create new resume
- `PUT /api/resumes/{id}` - Update resume
- `DELETE /api/resumes/{id}` - Delete resume

### Document Generation
- `GET /api/documents/{id}/pdf` - Download resume as PDF
- `GET /api/documents/{id}/docx` - Download resume as DOCX

## Usage

1. Access the application at `http://localhost:3000`
2. Click "Create New Resume" to start building your resume
3. Fill in your personal information, work experience, education, and skills
4. Save your resume and download it in PDF or DOCX format
5. Edit existing resumes from the main dashboard

## Database

The application uses MariaDB4j, an embedded MariaDB database that runs automatically with the Spring Boot application. No separate database installation is required.

## Customization

The resume format can be customized by modifying the document generation logic in:
- `DocumentGenerationService.java` for PDF/DOCX layout changes
- Vue components for form modifications