package se.iths.qvist99.labb3jdbc;

import java.time.LocalDate;

public interface OutInputHandler {
    String promptString(String message);

    LocalDate promptLocalDate(String message);

    double promptDouble(String message);

    void info(String message);

    int menu();
}
