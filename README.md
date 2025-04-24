                                            Medical Appointment Management System

A Spring Boot + Thymeleaf full-stack web application for managing patients, doctors, and appointments in a medical practice. It provides CRUD operations for patients and doctors, a user-friendly dashboard, Stripe integration for payments, email notifications via Mailtrap (both automated and manual), and appointment booking functionality. The application uses MySQL as its database.





Table of Contents

Features

Tech Stack

Prerequisites

Installation

Configuration

Running the Application

Usage








Features

Patient Management: Create, read, update, and delete patient records.

Doctor Management: CRUD operations for doctors.

Appointment Booking: Schedule, view, and manage appointments between patients and doctors.

Dashboard: Overview of total patients, doctors, upcoming appointments, and revenue.

Stripe Integration: Secure payment processing for appointment fees.

Email Notifications: Automatic and manual email notifications via Mailtrap for appointment confirmations and reminders.

MySQL Database: Persistent storage of all application data.



Tech Stack

Java 17

Spring Boot

Spring Data JPA

Thymeleaf

MySQL

Stripe Java SDK

JavaMailSender (Mailtrap)

Maven

Prerequisites

Java JDK 17

Maven 3.6+

MySQL database server

A Stripe account (for test and live API keys)

A Mailtrap account (for SMTP testing)

Git





Installation

Clone the repository

git clone https://github.com/syrinebenameur1/MEDICAL-SPRING.git
cd MEDICAL-SPRING

Build the project

mvn clean install




Configuration

Rename the file src/main/resources/application.properties.example to application.properties and set the following properties:

# MySQL Database
spring.datasource.url=jdbc:mysql://localhost:3306/medicaldb
spring.datasource.username=YOUR_DB_USERNAME
spring.datasource.password=YOUR_DB_PASSWORD
spring.jpa.hibernate.ddl-auto=update

# Stripe
stripe.publishable.key=pk_test_xxx
stripe.secret.key=sk_test_xxx

# Mail (Mailtrap)
spring.mail.host=smtp.mailtrap.io
spring.mail.port=2525
spring.mail.username=YOUR_MAILTRAP_USERNAME
spring.mail.password=YOUR_MAILTRAP_PASSWORD
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true

# Application
server.port=8080

Running the Application

Start the application with:

mvn spring-boot:run

Once started, visit http://localhost:8080 in your browser.

Usage

Dashboard: View statistics and summaries of patients, doctors, and appointments.

Patients: Navigate to Patients → Add Patient to create a new patient record.

Doctors: Navigate to Doctors → Add Doctor to manage doctor records.

Appointments: Go to Appointments → Book Appointment to schedule a new appointment, choose date, time, patient, and doctor.

Payments: Follow the Stripe payment flow to complete appointment booking.

Notifications: Email confirmations are sent automatically; manual notifications can be triggered via the dashboard.

Testing       MVN CLEAN INSTALL
              MVN SPRING-BOOT:RUN

