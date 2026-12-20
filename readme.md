# Task Manager API (Trello / Jira-ს მინი კლონი)

RESTful ვებ-სერვისი პროექტების, გუნდის წევრებისა და დავალებების სამართავად.  
სასწავლო გუნდური პროექტი (ვარიანტი C — Web Services).

## ტექნოლოგიების სტეკი
- **Java** (Spring Boot 3.4.3, ჩაშენებული **Apache Tomcat 10**)
- **RESTful Web Services** (CRUD ოპერაციები **Postman**-ის საშუალებით)
- **PostgreSQL** + **JDBC-დრაივერი** (Spring Data JPA / Hibernate)
- **Maven**

## ძირითადი ფუნქციონალი (REST API)

| მეთოდი | ენდპოინტი | აღწერა |
| :--- | :--- | :--- |
| `GET` | `/api/health` | Spring Boot-ისა და Tomcat-ის მუშაობის შემოწმება |
| `GET` | `/api/health/db` | PostgreSQL-თან JDBC კავშირის შემოწმება |
| `POST` / `GET` | `/api/users` | მომხმარებლის შექმნა / ყველა მომხმარებლის მიღება |
| `GET` / `PUT` / `DELETE` | `/api/users/{id}` | მომხმარებლის მიღება / განახლება / წაშლა |
| `POST` / `GET` | `/api/projects` | პროექტის შექმნა / ყველა პროექტისა და წევრების მიღება |
| `GET` / `PUT` / `DELETE` | `/api/projects/{id}` | პროექტის მიღება / განახლება / წაშლა |
| `POST` / `DELETE` | `/api/projects/{projectId}/members/{userId}` | პროექტში გუნდის წევრის დამატება / წაშლა |
| `POST` / `GET` | `/api/tasks` | დავალების შექმნა / დავალებების მიღება |
| `GET` | `/api/tasks?projectId=1&assigneeId=1` | დავალებების ფილტრაცია `project_id`-ისა და/ან `assignee_id`-ის მიხედვით |
| `GET` / `PUT` / `DELETE` | `/api/tasks/{id}` | დავალების მიღება / განახლება / წაშლა |
| `PUT` | `/api/tasks/{taskId}/status?value=DONE` | სტატუსის შეცვლა (`TODO`, `IN_PROGRESS`, `DONE`) |
| `PUT` | `/api/tasks/{taskId}/priority?value=HIGH` | პრიორიტეტის შეცვლა (`HIGH`, `MEDIUM`, `LOW`) |
| `PUT` | `/api/tasks/{taskId}/assign?userId=1` | დავალების მომხმარებელზე მიმაგრება (Assign) |

## პროექტის გაშვება (IntelliJ IDEA)
1. გახსენით პროექტი `pom.xml`-ის საშუალებით (*Open as Project*).
2. შექმენით PostgreSQL მონაცემთა ბაზა (`task_manager`) და გაუწერეთ კავშირის პარამეტრები ლოკალურად (უსაფრთხოების მიზნით კონფიგურაციის საიდუმლო მონაცემები რეპოზიტორიში არ ინახება).
3. გაუშვით `TaskManagerApplication`. სერვერი ხელმისაწვდომია მისამართზე `http://localhost:8080`.