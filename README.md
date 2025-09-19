# LibraNet – OOP Library System

**Assignment 2 – GyanSys Training**

A simple object-oriented library management system built in **Java**.
It manages **Books, Audiobooks, and E-Magazines**, each with specialized behavior while sharing common features like borrowing, returning, and availability.

---

## ✨ Features

* **Common Operations**: Borrow, return, and track availability
* **Fine Calculation**: Simple numeric fine system (₹10/day late return)
* **Specialized Behaviors**:

  * Books → track page count
  * Audiobooks → playable with duration
  * E-Magazines → archive issues
* **Robust Data Handling**: Error handling for invalid inputs & borrowing durations

---

## 📸 Output Screenshot

Here’s the sample output from running the program:

<img width="802" height="541" alt="image" src="https://github.com/user-attachments/assets/53f3bd5f-6153-4c00-a8b0-f1897a7715bf" />

---

## 🛠️ How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/Ankitaraj15/OOP-Library-System.git
   cd OOP-Library-System
   ```
2. Compile the Java files:

   ```bash
   javac Main.java
   ```
3. Run the program:

   ```bash
   java Main
   ```

---

## 📂 Project Structure

```
.
├── Main.java              # Entry point
├── LibraryItem.java       # Base abstract class
├── Book.java              # Book implementation
├── AudioBook.java         # Audiobook implementation (Playable)
├── EMagazine.java         # E-Magazine implementation
├── Playable.java          # Interface for audiobooks
├── LibraryManager.java    # Manages collections and borrowing
├── output assignment-2.png # Screenshot of output
```

---

## 📖 Notes

* Developed as part of **GyanSys Training – Assignment 2**
* Focused on **OOP concepts, reusability, and extensibility**

---
