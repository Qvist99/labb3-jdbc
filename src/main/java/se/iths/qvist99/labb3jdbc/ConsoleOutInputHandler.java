package se.iths.qvist99.labb3jdbc;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class ConsoleOutInputHandler implements OutInputHandler {

    @Override
    public String promptString(String message) {
        return IO.readln(message);
    }

    @Override
    public LocalDate promptLocalDate(String message) {
        boolean isValid = false;
        LocalDate userValueToLocalDate = null;

        while (!isValid) {
            String userInput = promptString(message + " yyyy-mm-dd: ");
            try {
                userValueToLocalDate = LocalDate.parse(userInput.trim());
                isValid = true;
            } catch (DateTimeParseException e) {
                info("Invalid date provide a valid date, try again!");
            }
        }

        return userValueToLocalDate;
    }

    @Override
    public double promptDouble(String message) {
        boolean isValid = false;
        double userValueToDouble = 0;

        while (!isValid) {
            String userChoice = promptString(message);

            try {
                userValueToDouble = Double.parseDouble(userChoice);
                isValid = true;
            } catch (NumberFormatException e) {
                info("Invalid value. Try again!");
                isValid = false;
            }

        }

        return userValueToDouble;
    }

    @Override
    public void info(String message) {
        IO.println(message);
    }

    @Override
    public int menu() {
        boolean isValid = false;
        int selectedValue = 0;

        while (!isValid) {
            String userChoice = IO.readln("""
                    1. Create new person
                    2. Show all persons
                    3. Exit
                    """
            );

            if (isValidNumber(userChoice)) {
                selectedValue = Integer.parseInt(userChoice);
                isValid = true;
            }
        }

        return selectedValue;
    }

    private boolean isValidNumber(String userInput) {
        int maxValue = 3;
        int minValue = 1;

        try {
            int finalValue = Integer.parseInt(userInput);

            if (!(finalValue <= maxValue && finalValue >= minValue)) {
                info("Please select a number between 1-3");
                return false;
            }

            return true;
        } catch (NumberFormatException e) {
            info("Not a valid number, try again! \n");
            return false;
        }
    }


}
