Disease Statistics

About the project
Disease Statistics is a Spring Boot application that provides disease statistics for India from two data sources: Disease.sh and John Hopkins. It exposes REST API endpoints to get the reported case counts and calculate an infected ratio.

The project uses five design patterns to keep the code organised and separate different responsibilities.
Technologies used
- Java
- Spring Boot
- Maven
- REST API
- Jackson for reading JSON data
- Lombok
- Postman for API testing
Design patterns used
1. Singleton
RestServiceGenerator provides a single shared RestTemplate instance. Its constructor is private, and the GetInstance() method creates the instance only when it is needed.
2. Adapter
IndianDiseaseStat defines a common method, GetActiveCount(). The DiseaseShStrategy and JohnHopkinsStrategy classes implement this interface so that the application can work with both data formats through the same method.
3. Factory
IndiaDiseaseStatFactory selects the required statistics strategy based on the SourceType value (DiseaseSh or JohnHopkins).
4. Facade
DiseaseCountFacade provides a simple interface for getting the Disease.sh count, the John Hopkins count, and the infected ratio. It uses the factory to select the appropriate strategy.
5. Chain of Responsibility
The authentication processors check credentials through a chain. The JWT processor is checked first, followed by the Basic authentication processor.
Project structure

src
└── main
    ├── java
    │   └── com.upgrad.patterns
    │       ├── Authentication
    │       ├── Config
    │       ├── Constants
    │       ├── Controllers
    │       ├── Entity
    │       ├── Filters
    │       ├── Interfaces
    │       ├── Middleware
    │       ├── Service
    │       └── Strategies
    └── resources
        ├── application.yml
        ├── DiseaseSh.json
        └── JohnHopkins.json
Requirements
- Java Development Kit (JDK)
- Maven (or use the Maven Wrapper included in this project)
- 
The Maven project is configured with Java 8 as its source/target version. A compatible JDK is required to build and run it.
How to run the project
1. Clone this repository:
   git clone <your-github-repository-url>
2. Open the project folder:
   cd <project-folder>
3. Build the project using the Maven Wrapper.
   .\mvnw.cmd clean install
4. Start the application.
   .\mvnw.cmd spring-boot:run
The application runs on port 8080, as configured in src/main/resources/application.yml.
API endpoints
All endpoints use the /v1/disease base path.

Method	Endpoint	Description
GET	/v1/disease/disease-sh-io/count	Returns the Disease.sh case count
GET	/v1/disease/john-hopkins/count	Returns the John Hopkins case count
GET	/v1/disease/infected-ratio?sourceType=DiseaseSh	Calculates the infected ratio using the selected source


For the infected-ratio endpoint, sourceType must be one of these values:
- DiseaseSh
- JohnHopkins
Authentication
The application includes an authentication filter. Send the following header with requests:
Authorization: Bearer upgrad
The code also supports its Basic authentication provider through these two headers:
Username: India
Password: India
These are the credential values currently checked by the project's authentication providers. They are example credentials for this assignment, not production authentication.
Testing with Postman
You can test the endpoints by creating GET requests in Postman and adding the authentication header shown above.

Example base URL:
http://localhost:8080

Example requests:
GET http://localhost:8080/v1/disease/disease-sh-io/count
GET http://localhost:8080/v1/disease/john-hopkins/count
GET http://localhost:8080/v1/disease/infected-ratio?sourceType=DiseaseSh
The project includes DiseaseSh.json and JohnHopkins.json in the resources folder. The current strategy implementations read these local JSON files to calculate the counts.
