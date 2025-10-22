# Timetable Conflict Checker - Frontend

This is the frontend application for the Timetable Conflict Checker. It can run in two modes:

## Standalone Mode (Current)
- **Status**: ✅ Working without backend
- **Data Storage**: Local browser storage
- **Features**: Add/delete classes, conflict detection, timetable display

## Full Stack Mode (With Java Backend)
- **Status**: Requires Java backend setup
- **Data Storage**: H2 in-memory database
- **Features**: All standalone features plus persistent storage

## How to Use

1. **Open the application**: Double-click `index.html` or open it in your web browser
2. **Add classes**: Click the "+ Add Class" button and fill in the form
3. **View conflicts**: The application automatically detects and highlights time conflicts
4. **Delete classes**: Click the "×" button on any class to remove it

## Switching to Full Stack Mode

To enable the Java backend:

1. **Install Maven**: Download and install Apache Maven from https://maven.apache.org/
2. **Install Java**: Ensure Java 17+ is installed
3. **Start the backend**:
   ```bash
   cd ../java-backend
   mvn spring-boot:run
   ```
4. **Update the frontend**: Change `USE_BACKEND = false` to `USE_BACKEND = true` in `index.html`

## Features

- ✅ Weekly timetable view (Monday-Friday, 8 AM - 3 PM)
- ✅ Add new classes with subject, day, time, instructor, and room
- ✅ Automatic conflict detection
- ✅ Delete classes
- ✅ Statistics display
- ✅ Responsive design
- ✅ Local storage persistence (standalone mode)
- ✅ Database persistence (full stack mode)

## Troubleshooting

- **"Error connecting to Java backend"**: This is normal in standalone mode. The app works without the backend.
- **Classes not saving**: Check if you're in standalone mode and local storage is enabled in your browser.
- **Conflicts not showing**: Make sure classes have overlapping times on the same day.

## Browser Compatibility

- Chrome 60+
- Firefox 55+
- Safari 12+
- Edge 79+
