# blog-api
Project Summary: Blog REST API
1. Project Goal
The objective was to build a complete, secure, and fully functional backend REST API for a blog application. We used Java and the Spring Boot framework to create a system that can manage blog posts.

2. Technologies Used
Core Language: Java (JDK 21)

Framework: Spring Boot (v3.5.7)

Build Tool: Maven

Database: PostgreSQL

API Testing: Postman

3. Core Spring Boot Modules
Spring Web: To build RESTful controllers (@RestController) that handle HTTP requests.

Spring Data JPA: To communicate with the PostgreSQL database using Java objects (Entities) instead of writing SQL.

Spring Security: To secure all API endpoints, requiring a username and password for access.

PostgreSQL Driver: The specific connector that allows Java to talk to PostgreSQL.

Lombok: A helper library to reduce boilerplate code (like getters, setters, and constructors).

4. Application Architecture
We built the application using a professional, layered architecture:

Controller Layer (PostController): The "front door" of our API. It handles incoming HTTP requests (like GET, POST), validates input, and sends back JSON responses.

Service Layer (PostService): The "brains" of the operation. It holds all the business logic (e.g., "to update a post, first find it, then update its fields, then save it").

Repository Layer (PostRepository): The "database phone line." This is an interface that extends JpaRepository and gives us powerful, built-in methods like save(), findById(), and delete().

Entity (Post.java): A Java class that acts as a blueprint for our posts table in the database.

DTO (PostDto.java): A "Data Transfer Object" used to pass clean data between the Controller and Service, hiding our internal database structure.

5. Features Built (Full CRUD)
We successfully built all four essential "CRUD" (Create, Read, Update, Delete) operations for our blog posts:

Create: POST /api/posts

Takes a JSON body and saves a new post to the database.

Returns a 201 Created status.

Read (All): GET /api/posts

Returns a JSON list of all posts in the database.

Returns a 200 OK status.

Read (By ID): GET /api/posts/{id}

Returns the single post that matches the ID in the URL.

Returns a 200 OK status.

If the ID doesn't exist, it returns a 404 Not Found error.

Update: PUT /api/posts/{id}

Takes a JSON body and updates the post that matches the ID.

Returns the updated post with a 200 OK status.

Delete: DELETE /api/posts/{id}

Deletes the post that matches the ID.

Returns a success message with a 200 OK status.

6. Key Challenges & Solutions
Database Permissions: We solved a permission denied for schema public error by making our blog_user the owner of the blog_db in pgAdmin.

Compilation Errors: We fixed package org.springframework.boot does not exist errors by running the project correctly with the Maven command (mvn spring-boot:run) instead of the basic Java runner.

Security (401 Unauthorized): We solved this in two parts:

By getting the auto-generated password from the terminal and using it with the username user in Postman's "Basic Auth".

By creating a SecurityConfig file to disable CSRF protection, which was blocking our POST, PUT, and DELETE requests.

Not Found Error: We built a custom ResourceNotFoundException to gracefully handle requests for posts that don't exist, returning a clean 404 Not Found status.

Code Mismatches: We fixed Unresolved compilation problem errors by ensuring our PostService interface correctly listed all the methods we implemented in the PostServiceImpl class.