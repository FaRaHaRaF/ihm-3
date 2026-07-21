# WordNest – bookstore management system

WordNest is a desktop bookstore application developed in Java using the Swing framework. The application allows users to browse a collection of books, add books to a shopping cart, review their selections, and proceed to checkout through a clean graphical user interface.

---

## Features

-  Browse a collection of books
-  Add books to the shopping cart
-  Remove books from the cart
-  Automatic cart total calculation
-  Checkout interface
-  Modern Java Swing graphical interface
-  Support for both English and Arabic book titles

---

## Technologies Used

- Java
- Java Swing
- MVC Architecture
- IntelliJ IDEA

---

## Project Structure

```
src/
│
├── assets/
├── controller/
│   ├── BookController.java
│   ├── CartController.java
│   └── UserController.java
│
├── model/
│   ├── Book.java
│   ├── ShoppingCart.java
│   └── User.java
│
├── utils/
│   ├── Constants.java
│   └── FileManager.java
│
├── view/
│   ├── MainWindow.java
│   ├── BookListPanel.java
│   ├── CartPanel.java
│   └── CheckoutForm.java
│
└── Main.java
```

---

## Application Features

### Home Page
- Browse available books
- View book covers
- Display book prices
- Add books to the shopping cart

### Shopping Cart
- View selected books
- Remove books
- Automatically calculate the total price

### Checkout
- Review order
- Complete checkout process

---

## How to Run

1. Clone the repository

```bash
git clone https://github.com/FarahHub/bookstore-management-system.git
```

2. Open the project in IntelliJ IDEA.

3. Build the project.

4. Run:

```
Main.java
```

---


## Future Improvements

- User authentication
- Database integration
- Search and filtering
- Categories
- Order history
- Persistent shopping cart
- Online payment integration

---

## Author

**Farah Ayache**

Java Desktop Application Project
