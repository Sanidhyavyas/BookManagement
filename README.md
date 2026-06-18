# BookManagement

A Java console application for managing a book inventory using **Hibernate ORM** and **MySQL**.

## Tech Stack

- Java 11
- Maven
- Hibernate 5.4.18
- MySQL 8

## Project Structure

```
com.book
├── entity/         → Book JPA entity
├── dao/            → BookDAO interface + BookDAOImpl
├── util/           → HibernateUtil (SessionFactory singleton)
└── main/           → BookManagementApp (console menu), TestHibernate
```

## Features

- Add a new book
- View all books
- Search book by ID
- Update book details
- Delete a book

## Setup

1. Create a MySQL database named `books`
2. Update `src/main/resources/hibernate.cfg.xml` with your DB credentials
3. Build with Maven: `mvn clean install`
4. Run `BookManagementApp` as a Java application

## Database

Hibernate auto-creates the `books` table on first run (`hbm2ddl.auto=update`).

| Column   | Type    |
|----------|---------|
| bookId   | INT (PK)|
| name     | VARCHAR |
| author   | VARCHAR |
| price    | DOUBLE  |
