# Spring Boot: Bean Validation and Centralized Exception Handling

## 1. Objective: Add Presentation Layer (P.L.) Validations

The objective is to validate incoming client data before it reaches the
Business Logic Layer (B.L.).

Examples:

-   First name cannot be blank.
-   Email must be valid.
-   Password must satisfy complexity requirements.
-   Registration amount must be within an acceptable range.
-   Registration date must be in the future.

### 1.1 Add the validation dependency

For Spring Boot 3.x and 4.x:

``` xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>
```

**Important:** Spring Boot 3 onwards uses `jakarta.validation`, not
`javax.validation`.

Hibernate Validator provides the implementation of Jakarta Bean
Validation.

### 1.2 Identify validation rules and add annotations

Add validation annotations to the properties of a Request DTO (or
another suitable POJO).

Example:

``` java
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class RegistrationRequest {

    @NotBlank(message = "First name cannot be blank")
    @Size(min = 4, max = 20,
          message = "First name must contain 4 to 20 characters")
    private String firstName;

    @NotBlank(message = "Last name cannot be blank")
    private String lastName;

    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Invalid email address")
    private String email;

    @NotBlank(message = "Password cannot be blank")
    @Pattern(
        regexp = "^(?=.*\\d)(?=.*[a-z])(?=.*[#@$*]).{5,20}$",
        message = "Password must contain a digit, lowercase letter and special character"
    )
    private String password;

    @NotNull(message = "Registration amount is required")
    @Min(value = 500, message = "Minimum amount is 500")
    @Max(value = 5000, message = "Maximum amount is 5000")
    private Integer amount;

    @NotNull(message = "Registration date is required")
    @Future(message = "Registration date must be in the future")
    private LocalDate registrationDate;
}
```

Useful validation annotations:

  Annotation           Purpose
  -------------------- -------------------------------------------------
  `@NotNull`           Value cannot be null
  `@NotBlank`          String cannot be null, empty or whitespace-only
  `@NotEmpty`          String or collection cannot be null or empty
  `@Size`              Checks string, collection, map or array size
  `@Email`             Checks email format
  `@Pattern`           Checks a regular expression
  `@Min`, `@Max`       Checks numeric limits
  `@Past`, `@Future`   Checks date/time constraints

**Note:** `@Min` and `@Max` do not reject null values. Combine them with
`@NotNull` when the field is mandatory.

`@Range` is a Hibernate Validator annotation. `@Min` and `@Max` are
standard Jakarta Validation annotations.

### 1.3 Validate a RequestBody using `@Valid`

``` java
@RestController
@RequestMapping("/api/registration")
public class RegistrationController {

    @PostMapping
    public ResponseEntity<?> register(
            @Valid @RequestBody RegistrationRequest request) {

        return ResponseEntity.ok("Registration successful");
    }
}
```

What happens internally?

1.  Spring MVC receives the HTTP request.
2.  Jackson unmarshals the JSON into the Java DTO.
3.  Spring invokes Bean Validation because of `@Valid`.
4.  If validation succeeds, the controller method executes.
5.  If validation fails, Spring raises
    `MethodArgumentNotValidException`.

**Observation:** The usual HTTP status is `400 Bad Request`.

Spring MVC has default exception resolution, but its default error
response may not match the API's desired error contract. We want to
return a controlled, consistent response instead.

### 1.4 Validate Path Variables and Request Parameters

Example:

``` java
@GetMapping("/user")
public ResponseEntity<?> getUser(
        @RequestParam
        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email")
        String email) {

    return ResponseEntity.ok(service.getUser(email));
}
```

One traditional approach is to add `@Validated` at the controller class
level:

``` java
@RestController
@RequestMapping("/api/users")
@Validated
public class UserController {
    // endpoints
}
```

Import:

``` java
import org.springframework.validation.annotation.Validated;
```

With class-level `@Validated`, Spring's method-validation interceptor
can raise `ConstraintViolationException`.

**Version-related clarification:** Spring Framework 6.1 onwards also
supports native MVC method validation. If constraints are declared
directly on controller method parameters without class-level
`@Validated`, Spring MVC can raise `HandlerMethodValidationException`
instead. The global exception handler should account for this when using
native MVC method validation.

------------------------------------------------------------------------

## 2. Problems with Default Exception Handling

There are two broad categories of exceptions in the application.

### A. Presentation Layer validation failures

Examples:

-   Invalid email.
-   Blank first name.
-   Password does not match the required pattern.

For the usual `@Valid @RequestBody` scenario, the exception is
`MethodArgumentNotValidException`.

### B. Business Layer exceptions

Examples:

-   Candidate not found.
-   Duplicate email.
-   Job not available.
-   Candidate has already applied for a job.

These are application-specific exceptions, such as:

``` java
throw new ResourceNotFoundException("Candidate not found");
```

Or:

``` java
throw new DuplicateResourceException("Email already registered");
```

### Why centralized exception handling?

Without centralized exception handling, there are two problems:

1.  Request-body validation exceptions occur before the controller
    method body executes. Therefore, method-level `try-catch` cannot
    catch the usual `@Valid @RequestBody` validation failures.
2.  Business exceptions could be handled using `try-catch` in individual
    controller methods, resulting in repetitive exception-handling code.

**Solution: Global Exception Handler.**

------------------------------------------------------------------------

## 3. Create a Global Exception Handler

### 3.1 Understand `@RestControllerAdvice`

``` java
@RestControllerAdvice
public class GlobalExceptionHandler {
}
```

`@RestControllerAdvice` is effectively a combination of:

-   `@ControllerAdvice`
-   `@ResponseBody`

  -----------------------------------------------------------------------
  Annotation                          Purpose
  ----------------------------------- -----------------------------------
  `@ControllerAdvice`                 Provides centralized advice to
                                      multiple controllers

  `@ResponseBody`                     Serializes the returned object into
                                      the HTTP response body

  `@RestControllerAdvice`             Combines both
  -----------------------------------------------------------------------

`@ControllerAdvice` was introduced in Spring 3.2.

For REST APIs, `@RestControllerAdvice` is generally the convenient
choice.

### 3.2 Handle `MethodArgumentNotValidException`

The exception provides access to the binding result:

``` java
e.getBindingResult().getFieldErrors();
```

It returns a `List<FieldError>`.

Useful methods in `FieldError`:

  Method                  Returns
  ----------------------- ---------------------------
  `getField()`            Name of the invalid field
  `getDefaultMessage()`   Validation error message

Suppose the incoming request is:

``` json
{
    "firstName": "",
    "email": "invalid-email",
    "password": "abc"
}
```

Extract the field errors:

``` java
Map<String, String> errors = new HashMap<>();

e.getBindingResult().getFieldErrors().forEach(error ->
    errors.put(error.getField(), error.getDefaultMessage())
);
```

The resulting map could look like:

``` json
{
    "firstName": "First name cannot be blank",
    "email": "Invalid email address",
    "password": "Password must contain a digit, lowercase letter and special character"
}
```

**Note:** A `Map<String, String>` retains only one message per field. To
retain multiple validation messages for the same field, use
`Map<String, List<String>>`.

### 3.3 Create common error response DTOs

Instead of returning plain strings, create reusable response DTOs.

``` java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse {

    private String message;
    private LocalDateTime timestamp;
}
```

For field-level validation errors:

``` java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ValidationErrorResponse {

    private String message;
    private LocalDateTime timestamp;
    private Map<String, String> errors;
}
```

This provides a structured response that a React frontend can easily
process.

### 3.4 Global Exception Handler implementation

``` java
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Handle P.L. validation failures

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationErrorResponse>
        handleMethodArgumentNotValidException(
            MethodArgumentNotValidException e) {

        Map<String, String> errors = new HashMap<>();

        e.getBindingResult().getFieldErrors().forEach(error ->
            errors.put(error.getField(), error.getDefaultMessage())
        );

        ValidationErrorResponse response =
            new ValidationErrorResponse(
                "Validation Failed",
                LocalDateTime.now(),
                errors
            );

        return ResponseEntity
            .badRequest()
            .body(response);
    }


    // Handle B.L. resource-not-found failures

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse> handleResourceNotFoundException(
            ResourceNotFoundException e) {

        ApiResponse response = new ApiResponse(
            e.getMessage(),
            LocalDateTime.now()
        );

        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(response);
    }


    // Handle duplicate-resource failures

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ApiResponse> handleDuplicateResourceException(
            DuplicateResourceException e) {

        ApiResponse response = new ApiResponse(
            e.getMessage(),
            LocalDateTime.now()
        );

        return ResponseEntity
            .status(HttpStatus.CONFLICT)
            .body(response);
    }
}
```

Additional imports:

``` java
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
```

For completeness, add handlers for `ConstraintViolationException` and,
where applicable, `HandlerMethodValidationException` for Path Variable
and Request Parameter validation approaches.

------------------------------------------------------------------------

## 4. How Does the Frontend Receive the Error?

Suppose React sends an invalid registration request.

The backend returns **HTTP 400 -- Bad Request**:

``` json
{
    "message": "Validation Failed",
    "timestamp": "2026-12-12T20:30:00",
    "errors": {
        "firstName": "First name cannot be blank",
        "email": "Invalid email address",
        "password": "Password must contain a digit, lowercase letter and special character"
    }
}
```

React can extract the errors and display them next to the respective
form fields.

Example:

``` javascript
catch (error) {
    if (error.response?.status === 400) {
        console.log(error.response.data.errors);
    }
}
```

------------------------------------------------------------------------

## 5. Test Using Postman or Swagger

### Test 1: Valid request

Expected: `200 OK` or `201 Created`, depending on the endpoint.

``` json
{
    "firstName": "Aarav",
    "lastName": "Sharma",
    "email": "aarav@gmail.com",
    "password": "aarav123#",
    "amount": 2000,
    "registrationDate": "2027-01-15"
}
```

### Test 2: Invalid request

Expected: `400 Bad Request`.

``` json
{
    "firstName": "",
    "lastName": "Sharma",
    "email": "invalid",
    "password": "abc",
    "amount": 100,
    "registrationDate": "2025-01-15"
}
```

Expected validation failures:

-   First name is blank.
-   Invalid email.
-   Invalid password.
-   Amount is below 500.
-   Registration date is in the past.

### Test 3: Business Layer failure

Expected: `404 Not Found` or `409 Conflict`, depending on the exception.

Try registering with an email that already exists.

Expected response:

``` json
{
    "message": "Email already registered",
    "timestamp": "2026-12-12T20:30:00"
}
```

------------------------------------------------------------------------

## 6. Summary

  ------------------------------------------------------------------------
  Requirement                         Solution
  ----------------------------------- ------------------------------------
  Validate RequestBody                `@Valid`

  Validate Path Variables / Request   `@Validated` or Spring MVC method
  Params                              validation

  Handle RequestBody validation       `MethodArgumentNotValidException`
  errors                              

  Handle traditional `@Validated`     `ConstraintViolationException`
  method validation errors            

  Handle native MVC method validation `HandlerMethodValidationException`
  errors                              

  Centralized exception handling      `@RestControllerAdvice`

  Handle a particular exception       `@ExceptionHandler`

  Return appropriate HTTP status and  `ResponseEntity`
  body                                

  Transfer error information          Error Response DTO
  ------------------------------------------------------------------------

### 

1.  Validation annotations should generally be applied to Request DTOs
    rather than JPA entities for incoming API validation. This keeps API
    validation rules separate from persistence models.
2.  `@Range` is a Hibernate Validator annotation, whereas `@Min` and
    `@Max` are standard Jakarta Validation annotations.
3.  Avoid exposing stack traces, SQL details, internal exception
    messages or sensitive information to REST clients. Log diagnostic
    details on the server instead.

### Key Takeaway

`@Valid` performs validation, while `@RestControllerAdvice` provides
centralized handling of validation failures and business exceptions.

This gives us consistent error responses across all REST endpoints.
