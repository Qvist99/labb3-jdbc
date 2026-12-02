package se.iths.qvist99.labb3jdbc;

public class Main {

    static void main() {
        OutInputHandler consoleOutInputHandler = new ConsoleOutInputHandler();
        PersonManager personManager = new PersonManager(consoleOutInputHandler);

        personManager.start();
        
    }


}
