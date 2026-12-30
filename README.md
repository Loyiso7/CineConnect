# CineConnect – Movie Theatre Booking System

A desktop **JavaFX** application for booking movie tickets and reserving seats in a 50-seat theatre.  
Built as a **group project** at **Sol Plaatje University**.**Loyiso Xalisa** came up with the idea and led the group.

## How to run in NetBeans

1. Unzip the project.
2. In NetBeans go to **File → Open Project** and select the `CineConnect` folder.
3. Click the green **Run Project** button (or press **F6**).

**Do not** use “Run File” on a single class. That often causes:

```
java.lang.NullPointerException: Location is required.
```

because the FXML resources are not copied onto the classpath when only one file is compiled.

## Features

- Login / Sign-up with validation
- Movie selection
- Interactive 50-seat grid (green = available, red = reserved)
- Prevents double booking
- Purchase flow

## Notes

- Large trailer `.mp4` files were removed to keep the repo small.
