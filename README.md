# 🤝 Donation Management System

## 📚 About the Project
This project implements a Donation Management System that coordinates the interaction between Admins, Donators, and Beneficiaries. It supports offering and requesting materials or services with eligibility rules and quantity validation. Developed as part of my first-year Object-Oriented Programming course, it focuses on applying core OOP principles such as inheritance, encapsulation, and polymorphism.

---

## 🗂️ Versions

### v1.0 — Initial Implementation (by hand)
The first version was written entirely manually without AI assistance.
While functional, it had several limitations:
- Incomplete encapsulation (public fields, missing getters/setters)
- Limited use of polymorphism and inheritance
- Inconsistent or missing exception handling
- Unorganized methods and minimal comments

### v2.0 — Refactored Version (with Claude AI assistance)
The second version is a clean, improved rewrite with the help of Claude (Anthropic).
Key improvements over v1:
- ✅ Proper encapsulation with getters/setters throughout all classes
- ✅ Better use of polymorphism and inheritance
- ✅ Cleaner and more consistent exception handling
- ✅ Well-organized methods with clear responsibilities
- ✅ Consistent and meaningful comments across all classes

---

## 🛠️ Technologies
- Java
- Object-Oriented Programming (OOP)

---

## 🏗️ Class Structure

| Class | Description |
|---|---|
| `Entity` | Abstract base class representing a donation item |
| `Material` | Extends Entity — physical items with quantity levels |
| `Service` | Extends Entity — volunteer services |
| `User` | Abstract base class for all users |
| `Admin` | Extends User — manages the organization |
| `Donator` | Extends User — can offer donations |
| `Beneficiary` | Extends User — can request donations |
| `Organization` | Manages donors, beneficiaries, and available donations |
| `RequestDonation` | Represents a donation request for a specific entity and quantity |
| `RequestDonationList` | A collection of RequestDonation objects |
| `Offers` | Extends RequestDonationList — tracks what a Donator wants to contribute |
| `Requests` | Extends RequestDonationList — tracks what a Beneficiary needs |
| `Menu` | Handles the user interface and navigation |

---

## 🎓 What I Learned
- **Inheritance & Polymorphism** — Building class hierarchies with abstract classes
- **Encapsulation** — Proper use of private fields, getters, setters, and wrappers
- **Exception Handling** — Custom exceptions for invalid actions
- **ArrayList Management** — Storing and manipulating collections of objects
- **OOP Design** — Modeling real-world systems with classes
- **Code Refactoring** — How to improve existing code systematically

--- 

## 🚀 How It Can Be Improved
- Add a graphical user interface (GUI)
- Add a database to persist data between sessions

--- 

## 📄 License
This project is licensed under the MIT License.

---

🎓 First-year university project | Object-Oriented Programming course | First Java project
