# PayApp Backend (Fintech Simulation System)

PayApp Backend is a Spring Boot–based REST API application designed to simulate a basic fintech system that handles user onboarding, authentication, account management,
and secure money transactions between users. The main objective of this project is to demonstrate real-world backend development practices by implementing features such 
as user registration with OTP verification, JWT-based authentication, automatic account creation with a default balance, and transactional money transfer functionality.
In this system, a user first registers by providing details like name, email, and mobile number, after which an OTP is generated and stored. Once the user verifies the
OTP, their account is activated, and an associated account is automatically created with a default balance of 1000. The user can then log in using their mobile number and
password, which returns a JWT token used to access secured endpoints. The application uses Spring Security with a custom JWT filter to protect APIs, ensuring that only 
authenticated users can perform operations such as transferring money, checking balance, and viewing transaction history.

The architecture of the project follows a layered structure consisting of Controller, Service, and Repository layers, ensuring clean separation of concerns and 
maintainability. The Controller layer handles incoming HTTP requests, the Service layer contains business logic such as validation and transaction processing, and the
Repository layer interacts with the database using JPA/Hibernate. The system uses a relational database like MySQL to store user details, account balances, and
transaction records. During a money transfer operation, the system validates the sender and receiver, checks for sufficient balance, deducts the amount from the sender,
credits it to the receiver, and stores the transaction details in the database, all within a transactional context using @Transactional to maintain data consistency. 
Additionally, global exception handling is implemented to manage errors such as user not found, insufficient balance, and unauthorized access, providing a robust and
user-friendly API response structure.

The application exposes multiple REST endpoints including user registration (/api/register), OTP verification (/api/verify-otp), login (/api/login), money transfer
(/api/transfer), balance check (/api/balance/{mobile}), and transaction history retrieval (/api/transactions/{userId}). All secured endpoints require a valid JWT token 
passed in the Authorization header as a Bearer token. The project has been thoroughly tested using Postman, and a Postman collection is included for easy API testing and
demonstration. The application can be run locally by configuring the database connection in the application.properties file and running the main Spring Boot application
class. Overall, this project showcases essential backend development skills including REST API design, authentication and authorization, database management, transaction
handling, and clean architecture, making it suitable for academic submission as well as professional portfolio demonstration.
