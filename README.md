# PROGRAMMING-POE
# Login and Registration System (Java)

## 📌 Project Description
This project is a simple Java console-based login and registration system.  
It allows a user to:
- Register by entering personal details
- Validate username, password, and cellphone number
- Login using registered credentials
- Receive a success or error message based on login status

---

## 🧠 Features

### Registration Validation
The system checks:
- Username must contain an underscore (_) and be no longer than 5 characters
- Password must:
  - Be at least 8 characters long
  - Contain at least one uppercase letter
  - Contain at least one number
  - Contain at least one special character
- Cellphone number must start with +27 and contain 9 digits after it

---

### Login System
- User must enter the correct username and password
- If correct → welcome message is displayed
- If incorrect → user is prompted to try again

---

## 📂 Project Structure
- `Main.java` → Handles user input and program flow
- `Login.java` → Handles validation, registration, and login logic

---

## ▶️ How to Run the Program

1. Open the project in NetBeans (or any Java IDE)
2. Make sure both files are inside the same package/project:
   - Main.java
   - Login.java
3. Run `Main.java`
4. Follow the console prompts

---

## 🔧 Technologies Used
- Java
- Scanner (for user input)
- Regex (for validation rules)

---

## 📌 Example Output
