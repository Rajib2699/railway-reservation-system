# 🚆 Railway Reservation System

A console-based Railway Reservation System built using **Java**, focusing on **Object-Oriented Design, layered architecture, and intelligent seat allocation**.

The application allows users to search trains, book tickets for multiple passengers, allocate seats based on passenger rules, view booking details, and manage ticket information.

---

## ✨ Key Features

### 🎟️ Ticket Booking
- Book tickets for multiple passengers under a single user.
- Validate seat availability before confirming a booking.
- Support different seat types such as:
  - Sleeper
  - AC 3 Tier
  - AC 2 Tier
  - General

### 👴 Senior Citizen Priority
Passengers aged **65 and above** are prioritized for **Lower Berths**.

If a lower berth is unavailable, the system allocates another available seat.

### 👶 Child Passenger Handling
Passengers below **5 years of age** do not require a separate seat.

### 👨‍👩‍👧‍👦 Family Seat Allocation
The system attempts to keep family members close together.

After allocating an initial seat, subsequent passengers are assigned seats based on their **proximity to already allocated family seats**.

For every available seat, the allocation logic compares its distance from existing family seats and selects the closest suitable seat.

Example:

```text
Already allocated: S4, S7

Available seats: S1, S2, S6, S8, S10

The system evaluates proximity to the already allocated
family seats and selects the best available option.
```

### 🔍 Nearest Seat Selection
A custom nearest-seat algorithm is used to:

1. Consider all previously allocated seats for the family.
2. Search for available seats near each allocated seat.
3. Calculate seat distance.
4. Find the closest candidate for each family seat.
5. Compare the candidates and allocate the overall nearest seat.

This allows the booking system to prioritize **family grouping rather than simply assigning the next available seat**.

---

## 🧠 Seat Allocation Strategy

The booking process follows the following approach:

```text
Start Booking
      │
      ▼
Validate Passenger Count
      │
      ▼
Check Available Seats
      │
      ▼
Sort Passengers by Age
      │
      ├── Age < 5
      │      └── No Seat Required
      │
      ├── Age >= 65
      │      ├── Try Lower Berth
      │      └── If unavailable → Allocate nearest/family seat
      │
      └── Normal Passenger
             ├── No family seat allocated yet
             │      └── Allocate available seat
             │
             └── Family seat already allocated
                    └── Find nearest available seat
```

---

## 🏗️ Project Architecture

The application follows a simple layered architecture:

```text
                    ┌──────────────┐
                    │     App      │
                    │ Console Entry│
                    └──────┬───────┘
                           │
                           ▼
                    ┌──────────────┐
                    │   Services   │
                    │ Booking Logic│
                    └──────┬───────┘
                           │
              ┌────────────┼────────────┐
              ▼            ▼            ▼
        ┌──────────┐ ┌──────────┐ ┌──────────┐
        │  Train   │ │   User   │ │ Ticket   │
        │ Service  │ │ Service  │ │ Repository│
        └────┬─────┘ └────┬─────┘ └────┬─────┘
             │            │            │
             ▼            ▼            ▼
        ┌──────────────────────────────────┐
        │      In-Memory Repositories      │
        └──────────────────────────────────┘
```

---

## 📂 Project Structure

```text
src
└── main
    ├── java
    │   ├── App.java
    │   │
    │   ├── DTO
    │   │   └── SearchTrainRequest.java
    │   │
    │   ├── Entities
    │   │   ├── Passenger.java
    │   │   ├── Seat.java
    │   │   ├── Ticket.java
    │   │   ├── Train.java
    │   │   └── User.java
    │   │
    │   ├── Enums
    │   │   ├── BerthType.java
    │   │   ├── Gender.java
    │   │   ├── SeatType.java
    │   │   └── TicketStatus.java
    │   │
    │   ├── Repository
    │   │   ├── PassengerRepository.java
    │   │   ├── TicketRepository.java
    │   │   ├── TrainRepository.java
    │   │   └── UserRepository.java
    │   │
    │   ├── RepositoryImplement
    │   │   ├── InMemoryTicketRepository.java
    │   │   ├── InMemoryTrainRepository.java
    │   │   └── InMemoryUserRepository.java
    │   │
    │   ├── Services
    │   │   ├── BookingServices.java
    │   │   ├── TrainServices.java
    │   │   └── UserServices.java
    │   │
    │   └── Utilities
    │       └── ValidationUtils.java
    │
    └── resources
        └── Storage
            └── Json
                └── User.json
```

---

## 🛠️ Technologies Used

- **Java**
- **Object-Oriented Programming**
- **Java Collections**
- **Gradle**
- **Git & GitHub**
- **IntelliJ IDEA**

---

## 🔑 Core Design Concepts

This project applies several important software design concepts:

- Separation of concerns
- Layered architecture
- Service layer abstraction
- Repository pattern
- In-memory data management
- DTO usage
- Enum-based domain modeling
- Encapsulation and object-oriented design
- Custom algorithmic seat allocation

---

## 🚀 How to Run

### Clone the repository

```bash
git clone https://github.com/Rajib2699/railway-reservation-system.git
```

### Navigate to the project

```bash
cd railway-reservation-system
```

### Build the project

#### Windows

```bash
.\gradlew.bat build
```

#### Linux / macOS

```bash
./gradlew build
```

You can also open the project in **IntelliJ IDEA** and run:

```text
App.java
```

---

## 📌 Example Use Case

Consider a booking containing:

```text
Passenger 1 → Age 68
Passenger 2 → Age 26
Passenger 3 → Age 23
Passenger 4 → Age 2
```

The allocation logic works as follows:

```text
1. Passenger Age 68
   → Prioritize Lower Berth

2. Passenger Age 26
   → Find the nearest available seat to the family seat

3. Passenger Age 23
   → Find the nearest available seat to all previously
     allocated family seats

4. Passenger Age 2
   → No separate seat required
```

This ensures that the system applies passenger-specific rules while attempting to keep the family seated together.

---

## 🔮 Future Improvements

Possible improvements for future versions:

- [ ] Add database persistence using MySQL or PostgreSQL
- [ ] Add concurrency handling for simultaneous bookings
- [ ] Prevent race conditions during seat allocation
- [ ] Add waitlist and RAC functionality
- [ ] Improve seat proximity lookup using optimized data structures
- [ ] Convert the application into a REST API using Spring Boot
- [ ] Add authentication and authorization
- [ ] Build a web-based frontend
- [ ] Add unit and integration tests
- [ ] Add Docker support

---

## 💡 What I Learned

While building this project, I focused on translating a real-world booking problem into software design and algorithms.

Key learning areas included:

- Designing domain entities and their relationships
- Separating business logic into service layers
- Implementing repository abstractions
- Working with Java Collections
- Sorting and prioritizing passengers
- Designing custom allocation algorithms
- Handling edge cases during seat booking
- Thinking about concurrency and race conditions in booking systems
- Structuring and packaging a Java application using Gradle

---

## 👨‍💻 Author

**Rajib Datta Roy**

GitHub: https://github.com/Rajib2699

---

⭐ If you found this project interesting, feel free to star the repository!