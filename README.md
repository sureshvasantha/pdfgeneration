# PDF Generation Service

A Spring Boot application that generates PDF documents (Purchase Orders and Invoices) from HTML templates with dynamic data.

## Tech Stack

- **Java Version**: 21
- **Framework**: Spring Boot 3.5.7
- **Build Tool**: Maven
- **PDF Generation Libraries**:
  - OpenHTML to PDF 1.0.10
  - iText 7 (8.0.2)
- **Template Engine**: Thymeleaf
- **Documentation**: OpenAPI/Swagger
- **Testing**: TestNG + Mockito
- **Other Tools/Libraries**:
  - Lombok
  - Spring WebFlux
  - Jackson for JSON processing
  - SLF4J for logging

## Project Structure

```
pdfgeneration/
├── src/
│   ├── main/
│   │   ├── java/com/freelance/
│   │   │   ├── Main.java                 # Application entry point
│   │   │   ├── config/                   # Configuration classes
│   │   │   ├── controller/               # REST controllers
│   │   │   ├── dto/                      # Data Transfer Objects
│   │   │   └── service/                  # Business logic
│   │   └── resources/
│   │       ├── templates/                # HTML templates
│   │       ├── fonts/                    # Font resources
│   │       └── application.properties    # Application configuration
│   └── test/
│       └── java/                         # Test classes
└── freelance-mock-api/                   # Mock server for development
```

## Features

- Generate PDF documents from HTML templates
- Support for Purchase Orders and Invoices
- Dynamic data binding using Thymeleaf
- RESTful API endpoints
- PDF/UA compliance support
- Mock API server for development
- Swagger UI for API documentation

## Prerequisites

- Java 21 or higher
- Maven 3.6 or higher
- Node.js (for mock API server)

## Setup and Running

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd pdfgeneration
   ```

2. **Start the Mock API Server**
   ```bash
   cd freelance-mock-api
   npm install
   npm run start:json
   ```
   The mock server will run on port 3001

3. **Run the Spring Boot Application**
   ```bash
   cd ..
   mvn clean install
   mvn spring-boot:run
   ```
   The application will start on port 8090

## API Endpoints

### PDF Generation Endpoints
- `GET /api/pdf/po` - Generate Purchase Order PDF
- `GET /api/pdf/invoice` - Generate Invoice PDF

### View Endpoints
- `GET /view/po/{id}` - View Purchase Order in HTML format
- `GET /view/invoice/{id}` - View Invoice in HTML format

### Documentation
- `GET /swagger-ui/index.html` - Swagger UI documentation

## Configuration

Key application properties (in `application.properties`):
- Server port: 8090
- Mock API URL: http://localhost:3001
- Logging configuration
- Thymeleaf template settings
- Jackson date format settings

## Development

### Adding New Templates
1. Create HTML template in `src/main/resources/templates`
2. Create corresponding DTO in `com.freelance.dto`
3. Add controller endpoint in `com.freelance.controller`
4. Update service layer as needed

### Testing
Run tests using Maven:
```bash
mvn test
```

## Troubleshooting

Common issues and solutions:
- Font rendering issues: Ensure proper font configuration in PdfService
- Template parsing errors: Verify HTML is well-formed XML
- API connection issues: Check if mock server is running

## Dependencies

- Spring Boot Starters (Web, WebFlux, Thymeleaf)
- OpenHTML to PDF
- iText 7
- Lombok
- Jackson
- TestNG
- Mockito

## License

MIT License

Copyright (c) 2025 PDF Generation Service

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.