# Task Manager API (мини-клон Trello / Jira)

RESTful веб-сервис для управления проектами, участниками команды и задачами.  
Учебный командный проект (Вариант C — Web Services).

## Стек технологий
- **Java** (Spring Boot 3.4.3, встроенный **Apache Tomcat 10**)
- **RESTful Web Services** (CRUD через **Postman**)
- **PostgreSQL** + **JDBC-драйвер** (Spring Data JPA / Hibernate)
- **Maven**

## Основные возможности (REST API)

| Метод | Эндпоинт | Описание |
| :--- | :--- | :--- |
| `GET` | `/api/health` | Проверка работы Spring Boot и Tomcat |
| `GET` | `/api/health/db` | Проверка подключения к PostgreSQL через JDBC |
| `POST` / `GET` | `/api/users` | Создать пользователя / получить всех пользователей |
| `GET` / `PUT` / `DELETE` | `/api/users/{id}` | Получить / обновить / удалить пользователя |
| `POST` / `GET` | `/api/projects` | Создать проект / получить все проекты с участниками |
| `GET` / `PUT` / `DELETE` | `/api/projects/{id}` | Получить / обновить / удалить проект |
| `POST` / `DELETE` | `/api/projects/{projectId}/members/{userId}` | Добавить / убрать участника из проекта |
| `POST` / `GET` | `/api/tasks` | Создать задачу / получить задачи |
| `GET` | `/api/tasks?projectId=1&assigneeId=1` | Фильтрация задач по `project_id` и/или `assignee_id` |
| `GET` / `PUT` / `DELETE` | `/api/tasks/{id}` | Получить / обновить / удалить задачу |
| `PUT` | `/api/tasks/{taskId}/status?value=DONE` | Изменить статус (`TODO`, `IN_PROGRESS`, `DONE`) |
| `PUT` | `/api/tasks/{taskId}/priority?value=HIGH` | Изменить приоритет (`HIGH`, `MEDIUM`, `LOW`) |
| `PUT` | `/api/tasks/{taskId}/assign?userId=1` | Назначить задачу на пользователя |

## Локальный запуск (IntelliJ IDEA)
1. Создайте базу данных `task_manager` в PostgreSQL.
2. В IntelliJ откройте **Run → Edit Configurations → TaskManagerApplication → Environment variables** и добавьте:
   ```
   DB_PASSWORD=ваш_пароль
   ```
   *(При необходимости также `DB_URL` и `DB_USERNAME`.)*
3. Запустите `TaskManagerApplication`. Сервер стартует на `http://localhost:8080`.

## Переменные окружения для облака (Neon + Render)
- `DB_URL` — JDBC-строка подключения к Neon (`jdbc:postgresql://<host>/<db>?sslmode=require`)
- `DB_USERNAME` — пользователь Neon
- `DB_PASSWORD` — пароль Neon
- `PORT` — задаётся хостингом автоматически (по умолчанию `8080`)
