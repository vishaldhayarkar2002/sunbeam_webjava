What is Thymeleaf?

Thymeleaf is a Server-Side Java Template Engine commonly used with Spring Boot to develop web applications.

Eg.

Suppose a user requests:

http://localhost:8080/ctx_path/users/list

The flow is:
Browser

HTTP Request

Spring MVC Controller

UserController

Model

Adds users list

Thymeleaf Template Engine

Processes list.html

Browser receives HTML

Rendered User list


The important point:

Thymeleaf dynamically generates HTML on the server side(Like JSP)

Unlike React, which typically renders UI in the browser, Thymeleaf processes templates on the server.


2. Project setup
For Spring Boot 4.x, add this Maven dependency:
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-thymeleaf</artifactId>
</dependency>


Typical project structure:
Store thymeleaf templates under
- <src>/<main>/<resources>/<templates>

- templates: Thymeleaf HTML files.
- static: CSS, JavaScript, images, etc.


Spring Boot automatically configures the Thymeleaf template resolver and view resolver.

Default configuration:
Property	        Default value
Prefix	            classpath:/templates/
Suffix	            .html
Template mode	    HTML
Encoding	        UTF-8

 If the controller returns - LVN
return "list";

Thymeleaf looks for:
src/main/resources/templates/list.html

3. Thymeleaf syntax 

 The fundamentals
Thymeleaf uses special attributes beginning with th:.

First, every Thymeleaf HTML page should declare the namespace:
<html xmlns:th="http://www.thymeleaf.org">


Let's understand the important syntax.
A. th:text - Display dynamic data

Controller:
@GetMapping("/welcome")
public String welcome(Model model) {

    model.addAttribute("message", "Welcome to Spring Boot");

    return "welcome";
}


Thymeleaf HTML:
<h2 th:text="${message}">Default Message</h2>

Browser output:
<h2>Welcome to Spring Boot</h2>

${message} accesses an attribute from the Model.
The original HTML text is replaced by the dynamic value.

For Literals
<h5 th:text="|Welcome 2 Thymeleaf - ${server_ts}|"></h5>


B. ${} - Variable expressions
This is the most frequently used Thymeleaf expression.

Suppose the controller has:
model.addAttribute("user_details", User);


You can access the User object's properties:
<p th:text="${user_details.id}"></p>

<p th:text="${user_details.name}"></p>

<p th:text="${user_details.email}"></p>


Think of ${user_details.name} as accessing:
user_details.getName()


C. th:each - Iteration
Suppose your controller has:
model.addAttribute("users", userRepository.findAll());


To display all users:
<tr th:each="u : ${users}">

    <td th:text="${u.id}"></td>

    <td th:text="${u.name}"></td>

    <td th:text="${u.email}"></td>

</tr>


Understand the syntax:
th:each="s : ${users}"


- users - Collection received from Model.
- u - Local iteration variable.
- Each iteration represents one User object.
Equivalent Java logic:
for(User u : users) {
    // generate HTML row
}


D. th:if and th:unless - Conditional rendering
Example:
<p th:if="${user != null}">
    User Found
</p>

th:unless is the opposite:
<p th:unless="${user == null}">
    User  Found
</p>
th:unless means render this HTML element unless the specified condition is TRUE.


To check collections:
<tr th:if="${#lists.isEmpty(users)}">
    <td colspan="4">No users found</td>
</tr>


Here #lists is a Thymeleaf utility object.

E. th:href - Staic as well as Dynamic hyperlinks
Suppose you want to edit a User.
<a th:href="@{/users/edit(id=${u.id})}">
    Edit
</a>
This generates:
/users/edit?id=101

In Spring MVC Controller
- Use @RequestParam annotation to bind incoming request parameter to method argument

Use  path variables(URI tenplate variables) for sending resource ids
<a th:href="@{/users/edit/{id}(id=${u.id})}">
    Edit
</a>
This generates:
/users/edit/101

In Spring MVC Controller
- Use @PathVariable annotation to bind incoming path variable  to method argument


Syntax	Purpose
${...}	Access model variables
@{...}	Generate URLs
*{...}	Access form-backing object properties


F. th:action - Form submission URL
<form th:action="@{/users/add}" method="post">

This dynamically generates the form's action URL.

Equivalent plain HTML:
<form action="/users/add" method="post">


G. th:object and th:field - Form binding
These are  important for CRUD applications.

Controller:
@GetMapping("/add")
public String showAddForm(Model model) {

    model.addAttribute("user", new User());

    return "add-User";
}


Thymeleaf:
<form th:action="@{/users/add}"
      th:object="${user}"
      method="post">

    Name:
    <input type="text" th:field="*{name}">

    Email:
    <input type="email" th:field="*{email}">

    Phone:
    <input type="text" th:field="*{phoneNo}">

    <button type="submit">Save</button>

</form>


What it means ?

th:object="${user}"

Associates the entire form with the User object.

th:field="*{name}"

Binds the input field to the name property of the User object.

It automatically generates the HTML attributes such as id, name and value.

For example:
<input type="text" th:field="*{name}">

generates something similar to:
<input type="text"
       id="name"
       name="name"
       value="Amit">


On form submission, Spring MVC binds the submitted values to the User object.

The *{} syntax is called a selection expression. It works relative to the object specified by th:object.

H. th:errors - Display validation errors
In User entity - suppose
@NotBlank(message = "Name is mandatory")
private String name;

Controller:
@PostMapping("/add")
public String addUser(
        @Valid User User,
        BindingResult result) {

    if(result.hasErrors()) {
        return "add";
    }

    userRepository.save(User);

    return "redirect:/users/list";
}


Thymeleaf:
<input type="text" th:field="*{name}">

<span th:if="${#fields.hasErrors('name')}"
      th:errors="*{name}">
</span>

#fields is a built-in Thymeleaf utility object that provides access to form-binding and validation information.
Here:
- #fields  Thymeleaf utility object.
- hasErrors()  Checks whether the specified field has validation errors.
- 'name'  Name of the form field.
It returns:
- true  Field has validation errors.
- false  No validation errors.

If the name is blank, the validation message appears next to the input field.

4. Three important expression types - Quick reference
Expression	Meaning	Example
${}	Variable expression	${User.name}
*{}	Selection expression	*{name}
@{}	URL expression	@{/users/list}
#{}	Message expression	#{User.title}
~{}	Fragment expression	~{fragments/header}


5. Thymeleaf vs JSP vs React
Feature	            JSP	    Thymeleaf	    React
Rendering	        Server	Server	        Usually client
HTML templates	    Yes	    Yes	            JSX
Java integration	JSP/EL	Spring MVC	    Via APIs
Data binding	    JSP EL	th:field	    State/forms
Iteration	        JSTL	th:each	        .map()

6. Summary
- Controller prepares data.
- Model carries data from Controller to View.
- Thymeleaf accesses Model attributes.
- Thymeleaf generates dynamic HTML.
- Browser displays the generated HTML.
Remember: Thymeleaf is not a replacement for Spring MVC. It is the View technology used along with Spring MVC.

Answer this

1. Which Thymeleaf attribute is used to iterate over a collection?

th:if

th:each

th:text




2. What does ${user.name} represent?

URL expression

Accessing a model object's property

Form submission



3. Which expression is used to generate URLs?

@{}

${}

*{}



4. What is the purpose of th:object?

Iterate over objects

Associate a form with a model object

Display validation errors




5. What does th:field="*{email}" do?

Creates a URL

Binds an input to the email property

Displays an error

