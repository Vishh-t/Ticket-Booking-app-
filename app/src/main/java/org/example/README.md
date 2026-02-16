# Train Ticket Booking System 🚂

A command-line Java application for booking train tickets with user authentication, seat management, and booking operations.

## Features

### Current Features ✅
- **User Authentication**
    - Sign up with encrypted password storage (BCrypt)
    - Login with credential verification
    - Unique user ID generation

- **Train Search**
    - Search trains by boarding and destination stations
    - Validates station order and availability
    - Case-insensitive station matching

- **Seat Booking**
    - Real-time seat availability display
    - Book specific seats (row and seat number)
    - Automatic ticket generation with unique IDs
    - Seat allocation tracking

- **Booking Management**
    - View all your bookings
    - Cancel bookings with automatic seat release
    - Ticket details include train info, journey details, and seat assignment

- **Data Persistence**
    - JSON-based local database
    - Separate files for users and trains
    - Automatic file creation and updates

## Project Structure

```
app/
├── src/main/java/org/example/
│   ├── entities/
│   │   ├── User.java           # User model with authentication
│   │   ├── Train.java          # Train model with seats and stations
│   │   └── Ticket.java         # Ticket model for bookings
│   ├── services/
│   │   ├── UserBookingServices.java  # Handles all user operations
│   │   └── TrainServices.java        # Manages train data
│   ├── utils/
│   │   └── UserServiceUtil.java      # Helper functions
│   └── localDb/
│       ├── Users.json          # User database
│       └── trains.json         # Train database
```

## Technologies Used

- **Java** - Core programming language
- **Jackson** - JSON serialization/deserialization
- **BCrypt (jBCrypt)** - Password hashing
- **UUID** - Unique identifier generation

## Prerequisites

- Java Development Kit (JDK) 8 or higher
- Maven or Gradle (for dependency management)
- A Java IDE (IntelliJ IDEA, Eclipse, VS Code recommended)

## Dependencies

Add these dependencies to your `pom.xml` (Maven):

```xml
<dependencies>
    <!-- Jackson for JSON processing -->
    <dependency>
        <groupId>com.fasterxml.jackson.core</groupId>
        <artifactId>jackson-databind</artifactId>
        <version>2.15.2</version>
    </dependency>
    
    <!-- BCrypt for password hashing -->
    <dependency>
        <groupId>org.mindrot</groupId>
        <artifactId>jbcrypt</artifactId>
        <version>0.4</version>
    </dependency>
</dependencies>
```

Or for Gradle (`build.gradle`):

```gradle
dependencies {
    implementation 'com.fasterxml.jackson.core:jackson-databind:2.15.2'
    implementation 'org.mindrot:jbcrypt:0.4'
}
```

## Setup Instructions

1. **Clone or download the project**
   ```bash
   git clone <your-repo-url>
   cd train-booking-system
   ```

2. **Set up the local database directory**
   ```bash
   mkdir -p app/src/main/java/org/example/localDb
   ```

3. **Create initial train data** (trains.json)

   The system expects a `trains.json` file at:
   `app/src/main/java/org/example/localDb/trains.json`

   Sample format:
   ```json
   [
     {
       "train_id": "t_2001",
       "train_no": "12951",
       "seats": [[1,1,1,0],[1,1,1,0],[0,1,1,1]],
       "station_times": {
         "Mumbai Central": "08:00:00",
         "Surat": "11:30:00",
         "Vadodara": "13:00:00",
         "Ahmedabad": "15:30:00"
       },
       "stations": ["Mumbai Central","Surat","Vadodara","Ahmedabad"]
     }
   ]
   ```

4. **Build the project**
   ```bash
   mvn clean install
   # or
   gradle build
   ```

5. **Run the application**
   ```bash
   java -jar target/train-booking-system.jar
   # or use your IDE's run configuration
   ```

## How to Use

### Menu Options

1. **Sign Up** - Create a new user account
2. **Log In** - Access your existing account
3. **Fetch Bookings** - View all your tickets
4. **Search Trains** - Find trains between stations
5. **Book a Seat** - Reserve a seat on a train
6. **Cancel Booking** - Cancel a ticket by ID
7. **Exit** - Close the application

### Sample Workflow

```
1. Sign Up
   → Enter name: John
   → Enter password: ****

2. Log In
   → Enter name: John
   → Enter password: ****

3. Search Trains
   → Boarding: Mumbai Central
   → Destination: Surat
   → [System shows available trains]

4. Book a Seat
   → [Select train, row, and seat number]
   → [System generates ticket ID]

5. Fetch Bookings
   → [View all your tickets]

6. Cancel Booking
   → Enter ticket ID: <ticket-id>
   → [Seat automatically released]
```

## Data Models

### User
- `user_id`: Unique identifier
- `name`: Username
- `password`: Plain password (not stored)
- `hash_password`: BCrypt hashed password
- `tickets_booked`: List of Ticket objects

### Train
- `train_id`: Unique identifier
- `train_no`: Train number
- `seats`: 2D array (0 = available, 1 = booked)
- `stations`: List of station names in order
- `station_times`: Map of station to arrival time

### Ticket
- `ticket_id`: Unique identifier
- `user_id`: Reference to user
- `train_id`: Reference to train
- `train_no`: Train number
- `boarding_station`: Start station
- `destination_station`: End station
- `date_of_travel`: Journey date
- `seat_row`: Row number
- `seat_number`: Seat number in row

## Future Enhancements (Planned)

- [ ] Date-based booking with availability calendar
- [ ] Payment integration
- [ ] Ticket pricing based on distance
- [ ] Multiple class types (Sleeper, AC, etc.)
- [ ] Waiting list management
- [ ] Email notifications
- [ ] Web interface (REST API)
- [ ] Database integration (MySQL/PostgreSQL)
- [ ] Admin panel for train management
- [ ] Booking history and analytics

## Troubleshooting

### Common Issues

**Issue**: `FileNotFoundException` for trains.json or Users.json
- **Solution**: Ensure the localDb directory exists and contains trains.json with valid data

**Issue**: Seats not updating after booking
- **Solution**: Check file permissions for the localDb directory

**Issue**: Password authentication failing
- **Solution**: Ensure BCrypt dependency is properly installed

**Issue**: Train not found after valid search
- **Solution**: Station names are case-insensitive but must match exactly (check spelling)

## Contributing

This is a learning project. Feel free to:
- Report bugs
- Suggest features
- Submit pull requests
- Ask questions

## Development Notes

- The application uses file-based JSON storage (not production-ready)
- Passwords are hashed using BCrypt with automatic salt generation
- All IDs are generated using Java's UUID
- Train seats are represented as 2D arrays for visual representation

## License

This project is created for educational purposes.

## Contact

For questions or debugging help, reach out through:
- GitHub Issues
- Email: visheshtaparia06@gmail.com


---

**Happy Coding! 🚀**

*Built with ☕ and Java*
