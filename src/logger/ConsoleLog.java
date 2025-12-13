package logger;

public class ConsoleLog implements LogChannel {
    @Override
    public void write(String message) {
        System.out.println("[Consola] " + message);
    }
}
