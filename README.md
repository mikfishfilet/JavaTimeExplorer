# Java Time Explorer

## Project Description

Java Time Explorer is a Java console application that demonstrates different features of Java's modern date and time API. The program allows users to select from eight different tools to work with dates, times, durations, time zones, and timestamps.

## Features

1. **Current Date and Time:** Displays the current date, time, and combined date and time.
2. **Date Formatting:** Displays the current date in three different formats.
3. **Date Parsing:** Accepts a date from the user and converts it into a LocalDate.
4. **Date Difference Calculator:** Calculates the years, months, and days between a past date and today.
5. **Future Date Countdown:** Calculates how many days remain until a future date.
6. **Time Duration Calculator:** Calculates the time between two times on the same day.
7. **Time Zone Converter:** Converts a Chicago meeting time into New York, Los Angeles, London, and Tokyo time.
8. **Instant Timestamp:** Displays the current machine-friendly timestamp.

## Java Classes Used

- LocalDate
- LocalTime
- LocalDateTime
- DateTimeFormatter
- Period
- Duration
- ChronoUnit
- ZonedDateTime
- ZoneId
- Instant
- Scanner

## Input Validation

The program uses exception handling to respond to invalid date and time formats. It also checks for invalid menu selections, dates in the future when calculating past-date differences, and dates in the past when calculating future countdowns.

## Screenshots
<img width="319" height="274" alt="image" src="https://github.com/user-attachments/assets/3acbfcb7-4075-45af-a212-cf3e58ebd060" />
<img width="449" height="440" alt="image" src="https://github.com/user-attachments/assets/a70ce525-52a3-4573-b8f0-c976855602b1" />
<img width="392" height="340" alt="image" src="https://github.com/user-attachments/assets/bfbc7e13-43ed-4c2f-8d64-1b9586aec238" />
<img width="366" height="491" alt="image" src="https://github.com/user-attachments/assets/cb8c2bda-3b4a-437e-9bf7-f0aa323a6829" />

## How to Run

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Open `src/JavaTimeExplorer.java`.
4. Run the JavaTimeExplorer class.
5. Select a menu option to explore the different date and time features.

## Reflection

I found `LocalDate` the easiest Java date/time class to understand because it simply works with dates and makes comparing dates straightforward. I found `ZonedDateTime` the most confusing because time zones and daylight saving time can make conversions more complicated. Using Java date/time classes is better than storing dates and times as strings because they allow the program to validate, compare, format, and calculate dates and times more easily. `Period` measures differences in years, months, and days, while `Duration` measures differences in hours, minutes, and seconds. Time zones are important in real software because people may be using an application in different locations, and incorrect time zone handling could cause missed meetings, incorrect schedules, or reminders appearing at the wrong time.

