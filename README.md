# 🛒 Online Store - Java OOP

A Java-based **Online Store Management System** developed as part of **Tuwaiq Academy Lab 3**.

The project demonstrates core **Object-Oriented Programming (OOP)** concepts including inheritance, polymorphism, encapsulation, method overriding, and object relationships.

## 📌 Project Overview

The system represents an online store that manages different types of media, including:

- 📚 Books
- 📖 Novels
- 🎓 Academic Books
- 🎬 Movies
- 🎵 Music

Users can interact with the store by adding media to their shopping cart, purchasing items, watching movies, listening to music, and managing their purchased media.

The project also includes a review and rating system for books.

## 🏗️ Class Structure

```text
                    ┌──────────────┐
                    │    Media     │
                    └──────┬───────┘
                           │
          ┌────────────────┼────────────────┐
          │                │                │
     ┌────▼────┐      ┌────▼────┐     ┌────▼────┐
     │  Book   │      │  Movie  │     │  Music  │
     └────┬────┘      └─────────┘     └─────────┘
          │
     ┌────┴─────────────┐
     │                  │
┌────▼─────┐     ┌──────▼────────┐
│  Novel   │     │ AcademicBook  │
└──────────┘     └───────────────┘


┌──────────┐
│   User   │
└──────────┘

┌──────────┐
│  Store   │
└──────────┘

┌──────────┐
│  Review  │
└──────────┘
```

## 📂 Project Classes

### `Media`

The parent class for all types of media.

**Attributes:**
- `title`
- `auteur`
- `ISBN`
- `price`

**Main methods:**
- `getMediaType()`
- `toString()`

### `Book`

Extends `Media` and represents books available in the store.

**Additional attributes:**
- `stock`
- `review`

**Main features:**
- Add reviews
- Calculate average rating
- Purchase books
- Check bestseller status
- Restock books
- Track available stock

A book is considered a bestseller when its average rating is **4.5 or higher**.

### `Novel`

Extends `Book` and represents novels.

**Additional attribute:**
- `genre`

The media type changes depending on the book's rating:

```text
Novel
Bestselling Novel
```

### `AcademicBook`

Extends `Book` and represents academic/educational books.

**Additional attribute:**
- `subject`

The media type changes depending on the book's rating:

```text
AcademicBook
Bestselling AcademicBook
```

### `Movie`

Extends `Media` and represents movies.

**Additional attribute:**
- `duration`

Movies can:
- Be watched by users
- Generate similar movie recommendations

Movies with a duration of **120 minutes or more** are classified as:

```text
Long Movie
```

### `Music`

Extends `Media` and represents music.

**Additional attribute:**
- `artist`

Music can:
- Be listened to by users
- Generate playlists based on the same author

Music priced at **10 or more** is classified as:

```text
Premium Music
```

### `Review`

Represents a review submitted for a book.

**Attributes:**
- `username`
- `rating`
- `comment`

Reviews are used to calculate the average rating of books.

### `User`

Represents a customer of the online store.

**Attributes:**
- `username`
- `email`
- `purchaseMediaList`
- `shoppingCart`

**Main features:**
- Add items to cart
- Remove items from cart
- Checkout
- Store purchased media

### `Store`

Represents the online store.

**Attributes:**
- `user`
- `media`

**Main features:**
- Add users
- Display registered users
- Add media
- Display available media
- Search for books by title

## 🧠 OOP Concepts Demonstrated

### 1. Inheritance

Different media types inherit common attributes and methods from `Media`.

```text
Media
├── Book
│   ├── Novel
│   └── AcademicBook
├── Movie
└── Music
```

### 2. Encapsulation

Class attributes are declared `private` and accessed through getters and setters.

Example:

```java
private String title;

public String getTitle() {
    return title;
}

public void setTitle(String title) {
    this.title = title;
}
```

### 3. Polymorphism

Different subclasses override the `getMediaType()` method from `Media`.

For example:

```java
@Override
public String getMediaType() {
    return "Movie";
}
```

The same method can therefore produce different results depending on the actual object type.

### 4. Method Overriding

Classes such as `Book`, `Movie`, `Music`, `Novel`, and `AcademicBook` override:

```text
getMediaType()
toString()
```

to provide behavior specific to each media type.

### 5. Object Relationships

The project also demonstrates relationships between objects.

```text
Store → Users
Store → Media
User → Shopping Cart
User → Purchased Media
Book → Reviews
```

## ⚙️ Main Program

The `Main` class demonstrates the functionality of the system.

The program:

1. Creates a store
2. Creates users
3. Creates different types of media
4. Adds media to the store
5. Adds reviews to books
6. Calculates average ratings
7. Checks bestseller status
8. Searches for books
9. Adds items to a shopping cart
10. Performs checkout
11. Purchases an academic book
12. Restocks a novel
13. Watches a movie
14. Recommends similar movies
15. Listens to music
16. Generates a music playlist
17. Displays registered users

## 🧪 Example Usage

Creating a novel:

```java
Novel novel = new Novel(
    "Solo Leveling",
    "Oda",
    "123-ABC",
    12.99,
    5,
    new ArrayList<Review>(),
    "Adventure"
);
```

Adding a review:

```java
novel.addReview(
    new Review("alice", 5, "Loved it!")
);
```

Checking the average rating:

```java
System.out.println(novel.getAverageRating());
```

Adding an item to a user's cart:

```java
user1.addToCart(novel);
```

Checking out:

```java
user1.checkOut();
```

Restocking a book:

```java
novel.restock(10);
```

## ▶️ How to Run

### Requirements

- Java JDK
- IntelliJ IDEA, Eclipse, or VS Code

### Run the Project

1. Clone the repository:

```bash
git clone https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
```

2. Open the project in your preferred Java IDE.

3. Compile the Java files.

4. Run:

```text
Main.java
```

## 📁 Project Structure

```text
OnlineStore/
│
├── AcademicBook.java
├── Book.java
├── Main.java
├── Media.java
├── Movie.java
├── Music.java
├── Novel.java
├── Review.java
├── Store.java
├── User.java
│
└── README.md
```

## 🎯 Learning Objectives

This project was created to practice:

- Java Object-Oriented Programming
- Classes and Objects
- Inheritance
- Polymorphism
- Encapsulation
- Method Overriding
- ArrayLists
- Object Relationships
- Basic business logic
- Working with collections of objects

## 👨‍💻 Author

**Turki Alghamdi**

Software Engineering Graduate  
King Fahd University of Petroleum & Minerals (KFUPM)

## 📚 Academic Context

**Tuwaiq Academy — Lab 3**

The project was developed as an implementation of the provided Online Store class structure and focuses on applying Java OOP principles in a practical project.
