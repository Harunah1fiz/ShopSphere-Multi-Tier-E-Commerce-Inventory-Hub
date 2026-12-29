# ShopSphere-Multi-Tier-E-Commerce-Inventory-Hub
A Java-based inventory and e-commerce management system developed as part of the SkillMe Java & Spring Boot Internship Program.

The project progressively evolves from a console-based inventory management application into a Spring Boot REST API.

## Week 1 — Products and Stock Management

A console-based inventory management system that allows users to manage products, track stock quantities and identify products requiring restocking.

### Features

- Add new products with unique IDs.
- List all available products.
- Increase and decrease product stock.
- Prevent negative stock quantities.
- Prevent duplicate product registration.
- Identify low-stock products using a configurable threshold.
- Validate user input and handle invalid operations.

### Technologies Used

- Java
- Java Collections Framework
- Git and GitHub

### Project Structure

```text
ShopSphere/
├──src/
├──── Main.java
├──── Product.java
├──── Inventory.java
├──── InputHelper.java
├── .gitignore
└── README.md
```

### Class Responsibilities

| Class | Responsibility |
|---|---|
| `Product` | Represents a product and enforces product validation and stock management rules. |
| `Inventory` | Manages product storage, retrieval, uniqueness and low-stock filtering. |
| `Main` | Handles console interaction and coordinates application operations. |
| `InputHelper` | Handles user input, numeric parsing and invalid input recovery. |

### Engineering Concepts Applied

- **Object-Oriented Programming:** Encapsulation and controlled modification of object state.
- **Separation of Concerns:** Separating business logic from console presentation.
- **Data Structures:** Using an `ArrayList` for product storage and a `HashMap` for efficient product retrieval.
- **Exception Handling:** Managing invalid input and product validation errors.
- **Defensive Copying:** Protecting the internal inventory collection from unintended structural modifications.
- **Business Rule Validation:** Maintaining valid product data and preventing invalid stock transactions.

### How to Run

#### Prerequisites

- Java Development Kit (JDK)
- Git (optional)

#### Compile the application

```bash
javac *.java
```

#### Run the application

```bash
java Main
```

### Application Menu

```text
Welcome to ShopSphere Inventory Hub!

1. Add Product
2. List Products
3. Increase Stock
4. Decrease Stock
5. Low Stock Alert
6. Exit

Enter your choice:
```

### Testing

Manual testing was performed to verify core application functionality, including:

- Valid product registration.
- Duplicate product rejection.
- Invalid product data rejection.
- Invalid numeric input handling.
- Successful stock adjustments.
- Prevention of negative stock.
- Low-stock threshold validation.
- Normal application termination.

## Development Roadmap

- [x] Week 1 — Products and Stock Management in Console
- [ ] Week 2 — Orders and File Storage
- [ ] Week 3 — Spring Boot REST API with H2 Database
- [ ] Week 4 — Validation, Testing and API Documentation

## Author

**Hafiz Haruna**

Software Engineering Graduate | Java Backend Developer in Training

Developed as part of the SkillMe Java & Spring Boot Internship Program.
