# Library Services (Scenario A)

**Course:** CSE336s Software Design Patterns, Ain Shams University

## Team

| Member | Student ID |
|---|---|
| Khaled Mohamed Hussein | 2301037 |
| Abdallah Hesham Nasr | 2300718 |
| Malak Hamdi ElKholy | 2300449 |
| Jana Sameh Hamed | 2301019 |

**Assigned scenario:** Scenario A, Library Services (circulation of books and reference materials).

## Java version

Java 8 or later. The code uses no newer language features. It was compiled with `--release 8` and run on OpenJDK 21. Our team's JDK: Java 21 (Temurin 21.0.13).

No external libraries are needed.

## Project layout

```
LibraryServices/
  README.md
  Design_Report.docx
  UML/            LibraryServices_UML.png, LibraryServices_UML.svg (class diagram), LibraryServices_UML.mmd (source)
  nbproject/, build.xml, manifest.mf   <- NetBeans project files
  src/
    libraryservices/LibraryServices.java   <- main class (the demo)
    controller/   LibraryController, CommandInvoker, LibraryCommand, BorrowCommand,
                  ReturnCommand, ReserveCommand, CancelReservationCommand
    view/         ConsoleView
    observer/     AuditLogger, MemberNotifier
    model/        LibraryFacade, Catalog, MemberRegistry, LoanLedger, Loan, Member,
                  LibraryItem, ItemType, LibraryException
    model/policy/ BorrowingPolicy, StudentPolicy, FacultyPolicy
    model/state/  ItemState, AvailableState, OnLoanState, OnHoldState
    model/event/  LibrarySubject, LibraryObserver, LibraryEventPublisher, LibraryEvent, EventType
```

## Patterns used

| Pattern | Problem it solves | Main classes |
|---|---|---|
| Strategy | Different loan limits and periods per membership category | BorrowingPolicy, StudentPolicy, FacultyPolicy, Member |
| State | An item reacts differently when available, on loan or on hold | ItemState, AvailableState, OnLoanState, OnHoldState, LibraryItem |
| Observer | Member notices and the audit log react to every change | LibrarySubject, LibraryEventPublisher, LibraryObserver, MemberNotifier, AuditLogger |
| Facade | One simple entry point to catalog, members and loans | LibraryFacade |
| MVC | Keep printing, request handling and rules separate | ConsoleView, LibraryController, the model classes |
| Command | Each request is an object, and a history of carried-out requests is kept | LibraryCommand, four concrete commands, CommandInvoker |

## How to run

Open a terminal in the `LibraryServices` folder (the one that contains `src`).

**Linux / macOS**
```
mkdir out
javac -d out $(find src -name "*.java")
java -cp out libraryservices.LibraryServices
```

**Windows (Command Prompt)**
```
dir /s /b src\*.java > sources.txt
mkdir out
javac -d out @sources.txt
java -cp out libraryservices.LibraryServices
```

**NetBeans:** File > Open Project, select the `LibraryServices` folder, then run the project (the main class is `libraryservices.LibraryServices`). The project is set to Java 11, so any JDK 11 or newer works. If NetBeans offers to update the build files, accept.

**Other IDE:** create a Java project, copy the folders inside `src` into its source packages, and run the class `libraryservices.LibraryServices`.

## Exact demonstration sequence

The program runs this fixed script (all in `LibraryServices.main`). Members: M1 Ali (Student policy), M2 Dr. Mona (Faculty policy). Items: B1 Clean Code, B2 Design Patterns, B3 Refactoring, B4 Java Concurrency, R1 Oxford Dictionary.

| Step | Calls | What it demonstrates | Expected result |
|---|---|---|---|
| 1. Setup | register M1 and M2; add B1, B2, B3, B4, R1; `showCatalog("M1")`; `search("M1", "design")`; `search("M9", "design")` | Register members, add items, list and search the catalog | All 5 items AVAILABLE; search finds Design Patterns; M9 is rejected with `Unknown member: M9` |
| 2. Strategy | M1 borrows B1, B3, B4; M2 borrows B2; M1 borrows R1 | Two policies, and the student limit | Student due in 14 days, faculty in 30 days; Ali's 4th item is rejected (limit of 3) |
| 3. State | M2 borrows B1; return R1 | Invalid operations | `Item is already on loan`; `Item is not on loan` |
| 4. Observer | M2 reserves B1 twice; return B1; M1 borrows B1; M2 borrows B1 | Reservation, hold, notifications | `number 1 in the waiting line`; duplicate rejected; Ali is told he returned it and Dr. Mona that it is held for her; Ali is rejected (`Item is on hold for Dr. Mona`); Dr. Mona borrows it (due in 30 days) |
| 4b. Cancel | M2 reserves B3; M2 cancels; M2 cancels again | Cancelling a reservation | Reservation confirmed, then `was cancelled`; second cancel rejected (`has no reservation`) |
| 5. Command | `showHistory()` | History of carried-out requests | 9 commands listed; rejected ones are not recorded |
| 6. Final state | `showCatalog("M1")`, `showLoans()`, audit log | Updated catalog, loans and audit log | B1-B4 ON_LOAN, R1 AVAILABLE; 4 current loans; 10 audit lines |

## Sample output

Due dates depend on the day you run the program, and the audit log times (shown here as `HH:MM:SS`) are the real clock time.

```

=== 1. SETUP: members and catalog (View -> Controller -> Facade -> Model) ===
--- Catalog ---
B1 | Clean Code | BOOK | AVAILABLE | waiting: 0
B2 | Design Patterns | BOOK | AVAILABLE | waiting: 0
B3 | Refactoring | BOOK | AVAILABLE | waiting: 0
B4 | Java Concurrency | BOOK | AVAILABLE | waiting: 0
R1 | Oxford Dictionary | REFERENCE | AVAILABLE | waiting: 0
--- Catalog ---
B2 | Design Patterns | BOOK | AVAILABLE | waiting: 0
[ERROR] Unknown member: M9

=== 2. STRATEGY: same action, two borrowing policies ===
[NOTICE] To Ali: You borrowed 'Clean Code', due 2026-12-30
[NOTICE] To Dr. Mona: You borrowed 'Design Patterns', due 2027-01-15
[NOTICE] To Ali: You borrowed 'Refactoring', due 2026-12-30
[NOTICE] To Ali: You borrowed 'Java Concurrency', due 2026-12-30
[ERROR] Ali reached the loan limit of Student (14 days, max 3)

=== 3. STATE: the item's current state rejects invalid operations ===
[ERROR] Item is already on loan
[ERROR] Item is not on loan

=== 4. OBSERVER: reservation and return notify the member and fill the audit log ===
[NOTICE] To Dr. Mona: You are number 1 in the waiting line for 'Clean Code'
[ERROR] Dr. Mona already reserved this item
[NOTICE] To Ali: You returned 'Clean Code'
[NOTICE] To Dr. Mona: 'Clean Code' is now held for you, borrow it now
[ERROR] Item is on hold for Dr. Mona
[NOTICE] To Dr. Mona: You borrowed 'Clean Code', due 2027-01-15

=== 4b. CANCEL a reservation ===
[NOTICE] To Dr. Mona: You are number 1 in the waiting line for 'Refactoring'
[NOTICE] To Dr. Mona: Your reservation for 'Refactoring' was cancelled
[ERROR] Dr. Mona has no reservation for this item

=== 5. COMMAND: history of executed requests (rejected ones are not recorded) ===
--- Command history ---
1. BORROW M1 -> B1
2. BORROW M2 -> B2
3. BORROW M1 -> B3
4. BORROW M1 -> B4
5. RESERVE M2 -> B1
6. RETURN B1
7. BORROW M2 -> B1
8. RESERVE M2 -> B3
9. CANCEL RESERVATION M2 -> B3

=== 6. FINAL STATE ===
--- Catalog ---
B1 | Clean Code | BOOK | ON_LOAN | waiting: 0
B2 | Design Patterns | BOOK | ON_LOAN | waiting: 0
B3 | Refactoring | BOOK | ON_LOAN | waiting: 0
B4 | Java Concurrency | BOOK | ON_LOAN | waiting: 0
R1 | Oxford Dictionary | REFERENCE | AVAILABLE | waiting: 0
--- Current loans ---
Dr. Mona -> Design Patterns | due 2027-01-15 | Faculty (30 days, max 10)
Ali -> Refactoring | due 2026-12-30 | Student (14 days, max 3)
Ali -> Java Concurrency | due 2026-12-30 | Student (14 days, max 3)
Dr. Mona -> Clean Code | due 2027-01-15 | Faculty (30 days, max 10)
--- Audit log ---
HH:MM:SS | BORROWED | Ali | Clean Code
HH:MM:SS | BORROWED | Dr. Mona | Design Patterns
HH:MM:SS | BORROWED | Ali | Refactoring
HH:MM:SS | BORROWED | Ali | Java Concurrency
HH:MM:SS | RESERVED | Dr. Mona | Clean Code
HH:MM:SS | RETURNED | Ali | Clean Code
HH:MM:SS | HOLD_READY | Dr. Mona | Clean Code
HH:MM:SS | BORROWED | Dr. Mona | Clean Code
HH:MM:SS | RESERVED | Dr. Mona | Refactoring
HH:MM:SS | RESERVATION_CANCELLED | Dr. Mona | Refactoring
```
