
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class JavaTimeExplorer {

    static Scanner scanner = new Scanner(System.in);

    // Date formats used throughout the program
    static DateTimeFormatter inputDateFormat =
            DateTimeFormatter.ofPattern("MM/dd/yyyy");

    static DateTimeFormatter longDateFormat =
            DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy");

    public static void main(String[] args) {

        int choice = 0;

        do {
            printMenu();

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        showCurrentDateAndTime();
                        break;
                    case 2:
                        formatDate();
                        break;
                    case 3:
                        parseDate();
                        break;
                    case 4:
                        calculateDateDifference();
                        break;
                    case 5:
                        countdownToFutureDate();
                        break;
                    case 6:
                        calculateTimeDuration();
                        break;
                    case 7:
                        convertTimeZones();
                        break;
                    case 8:
                        showInstantTimestamp();
                        break;
                    case 9:
                        System.out.println("Goodbye!");
                        break;
                    default:
                        System.out.println(
                                "Invalid choice. Please select 1-9."
                        );
                }

            } catch (NumberFormatException e) {
                choice = 0;
                System.out.println(
                        "Please enter a valid number from 1-9."
                );
            }

            System.out.println();

        } while (choice != 9);

        scanner.close();
    }

    // Displays the main menu
    public static void printMenu() {

        printDivider();
        System.out.println("       JAVA TIME EXPLORER");
        printDivider();

        System.out.println("1. Show current date and time");
        System.out.println("2. Format a date");
        System.out.println("3. Parse a date from text");
        System.out.println("4. Calculate age or event difference");
        System.out.println("5. Countdown to a future date");
        System.out.println("6. Calculate time duration");
        System.out.println("7. Convert time zones");
        System.out.println("8. Show current timestamp");
        System.out.println("9. Exit");

        printDivider();
    }

    // Displays a divider between sections
    public static void printDivider() {
        System.out.println("---------------------------------");
    }

    // Feature 1: Current date and time
    public static void showCurrentDateAndTime() {

        LocalDate currentDate = LocalDate.now();
        LocalTime currentTime = LocalTime.now();
        LocalDateTime currentDateTime = LocalDateTime.now();

        System.out.println("\nCurrent Date and Time");
        printDivider();

        System.out.println("Current Date: " + currentDate);
        System.out.println("Current Time: " + currentTime);
        System.out.println("Current Date and Time: " + currentDateTime);
    }

    // Feature 2: Date formatting
    public static void formatDate() {

        LocalDate today = LocalDate.now();

        DateTimeFormatter defaultFormat =
                DateTimeFormatter.ofPattern("yyyy-MM-dd");

        DateTimeFormatter shortFormat =
                DateTimeFormatter.ofPattern("MM/dd/yyyy");

        DateTimeFormatter longFormat =
                DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy");

        System.out.println("\nDate Formatting");
        printDivider();

        System.out.println(
                "Default Format: " + today.format(defaultFormat)
        );

        System.out.println(
                "Short Format: " + today.format(shortFormat)
        );

        System.out.println(
                "Long Format: " + today.format(longFormat)
        );
    }

    // Feature 3: Parse a date entered by the user
    public static void parseDate() {

        System.out.println("\nDate Parsing");
        printDivider();

        System.out.print(
                "Enter a date using MM/dd/yyyy format: "
        );

        String userInput = scanner.nextLine();

        try {
            LocalDate parsedDate =
                    LocalDate.parse(userInput, inputDateFormat);

            System.out.println(
                    "You entered: " + parsedDate.format(longDateFormat)
            );

        } catch (DateTimeParseException e) {
            System.out.println(
                    "Invalid date format. Please use MM/dd/yyyy."
            );
        }
    }

    // Feature 4: Calculate age or event difference
    public static void calculateDateDifference() {

        System.out.println("\nDate Difference Calculator");
        printDivider();

        System.out.print(
                "Enter a past date using MM/dd/yyyy format: "
        );

        String userInput = scanner.nextLine();

        try {
            LocalDate pastDate =
                    LocalDate.parse(userInput, inputDateFormat);

            LocalDate today = LocalDate.now();

            if (pastDate.isAfter(today)) {
                System.out.println(
                        "Please enter a date that is not in the future."
                );
                return;
            }

            Period difference = Period.between(pastDate, today);

            System.out.println("\nTime since that date:");
            System.out.println(
                    difference.getYears() + " years, "
                            + difference.getMonths() + " months, and "
                            + difference.getDays() + " days"
            );

        } catch (DateTimeParseException e) {
            System.out.println(
                    "Invalid date format. Please use MM/dd/yyyy."
            );
        }
    }

    // Feature 5: Countdown to a future date
    public static void countdownToFutureDate() {

        System.out.println("\nCountdown to a Future Date");
        printDivider();

        System.out.print(
                "Enter a future date using MM/dd/yyyy format: "
        );

        String userInput = scanner.nextLine();

        try {
            LocalDate futureDate =
                    LocalDate.parse(userInput, inputDateFormat);

            LocalDate today = LocalDate.now();

            if (futureDate.isBefore(today)) {
                System.out.println(
                        "That date is in the past. Please enter a future date."
                );
                return;
            }

            long daysRemaining =
                    ChronoUnit.DAYS.between(today, futureDate);

            System.out.println(
                    "Days until that date: " + daysRemaining
            );

        } catch (DateTimeParseException e) {
            System.out.println(
                    "Invalid date format. Please use MM/dd/yyyy."
            );
        }
    }

    // Feature 6: Calculate time duration
    public static void calculateTimeDuration() {

        System.out.println("\nTime Duration Calculator");
        printDivider();

        DateTimeFormatter timeFormat =
                DateTimeFormatter.ofPattern("HH:mm");

        try {
            System.out.print(
                    "Enter start time using HH:mm format: "
            );

            LocalTime startTime =
                    LocalTime.parse(scanner.nextLine(), timeFormat);

            System.out.print(
                    "Enter end time using HH:mm format: "
            );

            LocalTime endTime =
                    LocalTime.parse(scanner.nextLine(), timeFormat);

            if (endTime.isBefore(startTime)) {
                System.out.println(
                        "End time must be after start time."
                );
                return;
            }

            Duration duration =
                    Duration.between(startTime, endTime);

            long hours = duration.toHours();
            long minutes = duration.toMinutesPart();

            System.out.println("\nDuration:");
            System.out.println(
                    hours + " hours and " + minutes + " minutes"
            );

        } catch (DateTimeParseException e) {
            System.out.println(
                    "Invalid time format. Please use HH:mm (example: 08:30)."
            );
        }
    }

    // Feature 7: Convert time zones
    public static void convertTimeZones() {

        System.out.println("\nTime Zone Converter");
        printDivider();

        System.out.print(
                "Enter meeting date using MM/dd/yyyy format: "
        );

        String dateInput = scanner.nextLine();

        System.out.print(
                "Enter meeting time using HH:mm format: "
        );

        String timeInput = scanner.nextLine();

        try {
            LocalDate meetingDate =
                    LocalDate.parse(dateInput, inputDateFormat);

            LocalTime meetingTime =
                    LocalTime.parse(
                            timeInput,
                            DateTimeFormatter.ofPattern("HH:mm")
                    );

            ZoneId chicagoZone = ZoneId.of("America/Chicago");

            ZonedDateTime chicagoTime =
                    ZonedDateTime.of(
                            meetingDate,
                            meetingTime,
                            chicagoZone
                    );

            DateTimeFormatter zoneFormat =
                    DateTimeFormatter.ofPattern(
                            "EEEE, MMMM d, yyyy h:mm a z"
                    );

            System.out.println("\nMeeting Time");
            printDivider();

            System.out.println(
                    "Chicago: " + chicagoTime.format(zoneFormat)
            );

            System.out.println(
                    "New York: " +
                            chicagoTime.withZoneSameInstant(
                                    ZoneId.of("America/New_York")
                            ).format(zoneFormat)
            );

            System.out.println(
                    "Los Angeles: " +
                            chicagoTime.withZoneSameInstant(
                                    ZoneId.of("America/Los_Angeles")
                            ).format(zoneFormat)
            );

            System.out.println(
                    "London: " +
                            chicagoTime.withZoneSameInstant(
                                    ZoneId.of("Europe/London")
                            ).format(zoneFormat)
            );

            System.out.println(
                    "Tokyo: " +
                            chicagoTime.withZoneSameInstant(
                                    ZoneId.of("Asia/Tokyo")
                            ).format(zoneFormat)
            );

        } catch (DateTimeParseException e) {
            System.out.println(
                    "Invalid date or time. Please check your input formats."
            );
        } catch (DateTimeException e) {
            System.out.println(
                    "There was a problem with the date, time, or time zone."
            );
        }
    }

    // Feature 8: Display an Instant timestamp
    public static void showInstantTimestamp() {

        Instant currentInstant = Instant.now();

        System.out.println("\nCurrent Instant");
        printDivider();

        System.out.println(currentInstant);

        System.out.println(
                "\nAn Instant is useful for timestamps, logs, APIs, "
                        + "and databases because it represents a specific "
                        + "moment in time."
        );
    }
}
