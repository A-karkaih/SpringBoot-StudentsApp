# 🎓 Students App (Spring Boot)

A simple Spring Boot application to manage **Students**, their **Profiles**, and their **Schools**.  
This project demonstrates the use of **Spring Data JPA**, **Entity relationships**, and **Validation**.

---

## 🚀 Features
- **Students**
  - Create, read, update, delete students
  - Each student belongs to a school
  - Each student has a one-to-one profile
- **Schools**
  - Create and list schools
  - Each school has multiple students (One-to-Many relationship)
- **Profiles**
  - Each student has a unique profile (One-to-One relationship)

---

## 🛠 Tech Stack
- **Java 17+**
- **Spring Boot 3**
- **Spring Data JPA (Hibernate)**
- **Jakarta Validation**
- **H2 / MySQL** (configurable)
- **Jackson** for JSON serialization

---

## 📦 Entities & Relationships
- **School**
  - `@OneToMany` → Students
- **Student**
  - `@ManyToOne` → School  
  - `@OneToOne` → StudentProfile  
  - Validation on firstName/lastName
- **StudentProfile**
  - `@OneToOne` → Student
