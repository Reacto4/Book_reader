# Family Book Tracker

A small console app, written in Kotlin, for keeping track of which books the family is reading, who's reading what, how far they've got and how long they've spent at it.

I built it as an assignment, so it's a beginner project.

---

## What does it do?

- Keep a list of **books** (title, author, genre, year, page count).
- Keep a list of **readers** (everyone in the family).
- Link readers to books, so you can see who's reading what.
- Track each reader's **status** (To read, Reading, Finished), **pages read** and **rating** for each book.
- Log the **minutes** spent reading and see the total hours per reader.
- **Search and filter**: find books by title or author, filter by genre, find readers by name.
- Everything is **saved to JSON files**, so nothing is lost when you close the app.

---

## The menu

```
=============================
   FAMILY BOOK TRACKER
=============================
1. Books
2. Readers
3. Reading
4. Log reading time
5. Stats
0. Exit
```

| Option | What you can do |
|---|---|
| **1. Books** | Add, list, update and delete books. Search by title or author. Filter by genre. |
| **2. Readers** | Add, list, update and delete readers. Search by name. |
| **3. Reading** | Add a book to a reader, show a reader's books, update status, pages read or rating, and remove a book from a reader. |
| **4. Log reading time** | Pick a reader and one of their books, then enter the minutes read. |
| **5. Stats** | See each reader's books with pages read, plus hours read per reader and for the whole family. |
| **0. Exit** | Close the app (inside a submenu, 0 takes you back). |



## How the data fits together

This is the **many-to-many relationship**. One reader can read many books, and one book can be read by many readers. A third class, `Reading`, sits in the middle and joins the two.

```mermaid
erDiagram
    READER ||--o{ READING : has
    BOOK ||--o{ READING : "is read in"
    READER {
        int id
        string name
    }
    BOOK {
        int id
        string title
        string author
        string genre
        int year
        int pageCount
    }
    READING {
        int id
        int readerId
        int bookId
        string status
        int pagesRead
        int rating
        int totalMinutes
    }
```

A few things worth knowing:

- `Reading` only stores the **ids** of the reader and the book. It doesn't copy their details, so if you rename a book it changes in one place only.
- Ids never change. If you delete a reader, the others keep their ids. That's what keeps the links safe.
- `status` is one of `To read`, `Reading` or `Finished`.
- `rating` is 1 to 5. A rating of `0` means "not rated yet".
- Genres are `Fantasy`, `Sci-Fi`, `Mystery`, `Non-fiction` and `Other`.

---

## The rules the app keeps

The app won't let you do daft things. It shows a message and brings you back to the menu.

- Titles, authors and names can't be blank.
- The year has to be between 1000 and 2026, and the page count has to be above 0.
- Two readers can't have the same name (capitals don't matter).
- A reader can't be linked to the same book twice.
- Pages read can't be more than the book's page count.
- Reading the last page marks the book as **Finished**.
- Only **finished** books can be rated.
- Deleting a book or a reader also removes the readings linked to them, so nothing is left pointing at something that's gone.

---

## How the code is organised

I used a **service-based architecture**, where each part has one job.

```
src/main/kotlin/
├── Main.kt          Creates everything and starts the menu
├── model/           Book, Reader, Reading (just hold the data)
├── service/         BookService, ReaderService, ReadingService (the rules)
├── console/         The menus (the only code that prints and reads input)
└── utils/           Input helpers, constants and file helpers
```

| Layer | Its job |
|---|---|
| **model** | Holds the data and knows how to print itself. Nothing else. |
| **service** | The business rules: checking input, linking readers to books, calculating totals. It never prints or reads from the keyboard. |
| **console** | Shows menus, reads what you type and prints the results. Catches errors from the services and shows the message. |
| **utils** | Small reusable helpers: reading a valid number, a non-blank word, a choice from a list, and reading and writing files. |

The services throw an error with a clear message when a rule is broken. The console catches it and shows the message, so the program doesn't crash.

---



## What it's built with

- **Kotlin**
- **Gradle**
- **kotlinx-serialization-json** for saving and loading the JSON files

---


## Author

Made by [Reacto4](https://github.com/Reacto4).
