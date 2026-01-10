# Payment Gateway Integration for E-Commerce Application

**Author:** Thaveedh

## Problem Statement
E-commerce applications require a secure and reliable way to process online payments.  
Without proper backend validation and structured design, payment handling can lead to failures, security issues, and inconsistent order states.

---

## Solution
This project implements a payment gateway integration for an e-commerce application using **Java with Object-Oriented Programming (OOP) principles**.  
The system handles order creation, payment initiation, verification, and status updates in a clean, modular, and scalable way.

The design follows real-world payment flow and backend best practices.

---

## Features
- Secure online payment processing
- Order-based payment initiation
- Server-side payment verification
- Success and failure handling
- Transaction status management
- Modular OOP-based design
- Easy integration with e-commerce systems

---

## Tech Stack
**Backend**
- Java

**Design Principles**
- Object-Oriented Programming (OOP)
- Encapsulation, Abstraction, Inheritance, Polymorphism

**Payment**
- Payment Gateway API (Razorpay / Stripe / equivalent)

**Security**
- Secure API key handling using environment variables
- Signature verification

**Frontend**
- HTML
- CSS
- JavaScript

---

## Architecture Overview
1. User places an order in the e-commerce application  
2. Order object is created and persisted  
3. Payment service initiates a transaction with the payment gateway  
4. User completes payment through the gateway interface  
5. Payment response is sent back to the backend  
6. Payment verifier validates the transaction  
7. Order status is updated based on payment result  

---

## How to Run the Project

### Prerequisites
- Java 8+
- Maven
- Payment Gateway test credentials

### Steps
```bash
git clone https://github.com/thaveedh/PayentGateway.git
cd PayentGateway
mvn clean install
mvn spring-boot:run
