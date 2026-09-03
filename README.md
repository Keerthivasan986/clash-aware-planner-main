# Clash-Aware Planner - Timetable Conflict Checker

A full-stack web application for managing class schedules and automatically detecting time conflicts. This project demonstrates modern full-stack development with a responsive frontend and robust Java backend.

## 📋 Project Overview

The **Clash-Aware Planner** is an intelligent timetable management system that helps students and educators organize class schedules while automatically detecting scheduling conflicts. The application operates in two modes:

- **Standalone Mode**: Fully functional in the browser with local storage persistence
- **Full Stack Mode**: Enhanced capabilities with a Java/Spring Boot backend and H2 database

## ✨ Features

- ✅ **Weekly Timetable View**: Visualize classes for Monday-Friday, 8 AM - 3 PM
- ✅ **Add Classes**: Input subject name, day, time, instructor, and room information
- ✅ **Automatic Conflict Detection**: Real-time detection of overlapping class schedules
- ✅ **Visual Conflict Highlighting**: Easily identify conflicting classes in the timetable
- ✅ **Delete Classes**: Remove classes from the schedule
- ✅ **Statistics Display**: View total classes and conflict count
- ✅ **Responsive Design**: Works seamlessly on desktop and mobile devices
- ✅ **Data Persistence**: Local browser storage in standalone mode, database in full stack mode
- ✅ **REST API**: Full-featured backend API for advanced operations

## 🏗️ Project Structure

```
clash-aware-planner-main/
├── java-backend/              # Spring Boot REST API
│   ├── pom.xml               # Maven configuration
│   ├── README.md             # Backend documentation
│   └── src/
│       └── main/
│           ├── java/         # Java source code
│           │   └── com/example/clashawareplanner/
│           │       ├── ClashAwarePlannerApplication.java
│           │       ├── controller/        # REST endpoints
│           │       ├── model/             # Entity classes
│           │       ├── repository/        # Data access layer
│           │       └── service/           # Business logic
│           └── resources/
│               └── application.properties # Configuration
└── java-frontend/             # HTML/CSS/JavaScript UI
    ├── index.html            # Main application
    ├── reset.html            # Reset page
    └── README.md             # Frontend documentation
```

## 🛠️ Technology Stack

### Frontend
- **HTML5**: Semantic markup and structure
- **CSS3**: Styling and responsive design
- **JavaScript (ES6+)**: Client-side logic and DOM manipulation
- **LocalStorage API**: Browser-based data persistence

### Backend
- **Java 17+**: Programming language
- **Spring Boot 2.x+**: Web framework and application container
- **Spring Data JPA**: Object-relational mapping
- **H2 Database**: In-memory relational database
- **Maven**: Dependency management and build tool

## 🎯 How It Works

### Architecture Overview

```
┌─────────────────────────────────────────────────────────┐
│                    Web Browser                          │
│  ┌─────────────────────────────────────────────────┐    │
│  │           Frontend (HTML/CSS/JS)                │    │
│  │  • User Interface                               │    │
│  │  • Form Handling                                │    │
│  │  • Local Storage Management                     │    │
│  │  • Conflict Detection (Client-side)             │    │
│  └─────────────────────────────────────────────────┘    │
└─────────────────────────────────────────────────────────┘
                           ↕ (HTTP Requests)
┌──────────────────────────────────────────────────────────┐
│              Java Spring Boot Backend                    │
│  ┌──────────────────────────────────────────────────┐    │
│  │  REST API Controllers                            │    │
│  │  • /api/class-schedules (GET, POST, PUT, DELETE) │    │
│  ├──────────────────────────────────────────────────┤    │
│  │  Service Layer                                   │    │
│  │  • Business Logic                                │    │
│  │  • Conflict Calculation                          │    │
│  │  • Data Validation                               │    │
│  ├──────────────────────────────────────────────────┤    │
│  │  Repository Layer (Spring Data JPA)              │    │
│  │  • Database Operations                           │    │
│  │  • Query Methods                                 │    │
│  └──────────────────────────────────────────────────┘    │
└──────────────────────────────────────────────────────────┘
                           ↕
┌──────────────────────────────────────────────────────────┐
│                   H2 Database                            │
│  • ClassSchedule Table                                   │
│  • Persistent Storage                                    │
└──────────────────────────────────────────────────────────┘
```

### Workflow

#### 1. **Adding a Class**
- User fills in the form with: Subject, Day, Time, Instructor, Room
- Frontend validates input
- Class is stored (locally in standalone mode, or via backend API in full stack mode)
- Timetable is refreshed with the new class

#### 2. **Conflict Detection**
- When a new class is added, the system checks if it overlaps with existing classes
- Conflict detection algorithm:
  - Compares the new class's time slot with all existing classes
  - Checks if it's on the same day
  - Identifies overlapping time periods
  - Marks conflicting classes for visual indication

#### 3. **Display & Visualization**
- Classes are displayed in a grid layout (Monday-Friday, hourly slots)
- Conflicting classes are highlighted with a distinct color (red background)
- Statistics (total classes, conflicts) are displayed at the top

#### 4. **Data Persistence**
- **Standalone Mode**: Uses browser's LocalStorage API to save classes
- **Full Stack Mode**: Sends data to backend API, which stores in H2 database

## 🚀 Getting Started

### Prerequisites
- **Web Browser**: Modern browser (Chrome, Firefox, Edge, Safari)
- **For Full Stack Mode**:
  - Java 17 or later
  - Apache Maven 3.6 or later

### Quick Start (Standalone Mode)

1. **Navigate to the frontend folder**:
   ```bash
   cd clash-aware-planner-main/java-frontend
   ```

2. **Open in browser**:
   - Double-click `index.html`, or
   - Right-click `index.html` → "Open with" → Select browser

3. **Start using**:
   - Click "+ Add Class" to add classes
   - Classes are automatically saved to browser storage
   - Conflicts are detected and highlighted in red

### Full Stack Setup

#### Step 1: Start the Backend Server

1. **Navigate to backend folder**:
   ```bash
   cd clash-aware-planner-main/java-backend
   ```

2. **Install dependencies and run**:
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

3. **Verify backend is running**:
   - Server starts at `http://localhost:8080`
   - API endpoints available at `http://localhost:8080/api/class-schedules`

#### Step 2: Configure Frontend

1. **Open `index.html` in a text editor**
2. **Find the line**: `const USE_BACKEND = false;`
3. **Change to**: `const USE_BACKEND = true;`
4. **Save the file**
5. **Open `index.html` in browser**

#### Step 3: Use the Application

- Add, view, and delete classes
- All data is now stored in the backend database
- Conflicts are detected by both frontend and backend

## 📖 Usage Guide

### Adding a Class

1. Click the **"+ Add Class"** button
2. Fill in the form:
   - **Subject**: Class name (e.g., "Mathematics", "Physics")
   - **Day**: Select from Monday-Friday
   - **Time**: Select start time (8 AM - 2 PM)
   - **Instructor**: Teacher/professor name
   - **Room**: Classroom location (e.g., "Room 101")
3. Click **"Add"** button
4. Class appears in timetable

### Viewing Conflicts

- **Red highlighted cells**: Indicate conflicting classes
- **Conflict notification**: "Conflicting classes found!" message appears
- **Statistics**: Shows "Conflicts: X" at the top

### Deleting a Class

1. Find the class in the timetable
2. Click the **"×"** button on the class card
3. Confirm deletion
4. Class is removed and timetable updates

### Resetting the Schedule

1. Click the **"Reset"** button (if in standalone mode)
2. Or navigate to `reset.html` for a reset page
3. All classes are cleared

## 🔌 API Reference (Full Stack Mode)

### Base URL
```
http://localhost:8080/api/class-schedules
```

### Endpoints

#### Get All Classes
```http
GET /api/class-schedules
```

#### Get Class by ID
```http
GET /api/class-schedules/{id}
```

#### Create New Class
```http
POST /api/class-schedules
Content-Type: application/json

{
  "subject": "Mathematics",
  "day": "MONDAY",
  "time": "09:00",
  "instructor": "Dr. Smith",
  "room": "Room 101"
}
```

#### Update Class
```http
PUT /api/class-schedules/{id}
Content-Type: application/json

{
  "subject": "Physics",
  "day": "TUESDAY",
  "time": "10:00",
  "instructor": "Dr. Jones",
  "room": "Room 102"
}
```

#### Delete Class
```http
DELETE /api/class-schedules/{id}
```

## 🐛 Troubleshooting

### "Error connecting to Java backend"
- This error appears in standalone mode (normal)
- To use backend, ensure server is running on `localhost:8080`
- Check backend setup instructions above

### Classes not saving
- **Standalone mode**: Ensure browser allows LocalStorage
- **Full Stack mode**: Verify backend is running (`mvn spring-boot:run`)

### Conflicts not detected
- Ensure classes have same day
- Check time overlap (e.g., 9 AM-10 AM overlaps with 9:30 AM-10:30 AM)
- Conflicts only show for overlapping time slots

### Backend won't start
- Ensure Java 17+ is installed: `java -version`
- Ensure Maven is installed: `mvn -version`
- Check if port 8080 is already in use
- Run `mvn clean install` before `mvn spring-boot:run`

## 📚 Components

### Frontend (`java-frontend/`)
- Interactive user interface
- Real-time conflict detection
- Local storage persistence
- Responsive grid timetable display

**See**: [Frontend README](java-frontend/README.md)

### Backend (`java-backend/`)
- Spring Boot REST API
- JPA entity mapping
- Service layer with business logic
- Repository pattern for data access
- H2 in-memory database

**See**: [Backend README](java-backend/README.md)

## 💡 Key Concepts Demonstrated

- **Full-Stack Development**: Frontend-Backend separation with API integration
- **REST API Design**: RESTful endpoints for CRUD operations
- **Database Design**: Entity relationships and ORM
- **Conflict Detection Algorithm**: Efficient time slot comparison
- **Client-Server Communication**: HTTP requests and JSON responses
- **Responsive Web Design**: Mobile-friendly UI
- **Object-Oriented Programming**: Classes, inheritance, polymorphism
- **Spring Framework Patterns**: Dependency injection, service layer pattern

## 🔄 Workflow Diagram

```
User Input (Add Class)
    ↓
Frontend Validation
    ↓
[Standalone] Save to LocalStorage  OR  [Full Stack] Send to Backend API
    ↓                                        ↓
Display in Timetable                   Backend Processes
    ↓                                        ↓
Detect Conflicts (Client-side)         Save to Database
    ↓                                        ↓
Highlight Conflicts                     Detect Conflicts (Server-side)
    ↓                                        ↓
Update Statistics                       Return JSON Response
    ↓                                        ↓
Display to User  ←──────────────────────────┘
```

## 📝 Notes

- Time slots are in 1-hour increments (8 AM - 3 PM)
- Days are Monday through Friday
- Classes cannot span multiple days
- Conflicts are detected automatically without user intervention
- Data persists across browser sessions (standalone mode)

## 🤝 Contributing

To extend this project:

1. **Add new features** in the frontend (index.html)
2. **Extend the backend** API with more endpoints
3. **Enhance the UI** with additional styling
4. **Add validation** rules for class scheduling

## 📄 License

This project is part of an educational initiative to demonstrate full-stack web development concepts.

---

**For detailed information**, refer to the README files in individual folders:
- [Backend Details](java-backend/README.md)
- [Frontend Details](java-frontend/README.md)