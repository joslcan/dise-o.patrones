package logger;

public class SystemLogger {
    private LogChannel channel;

    public SystemLogger(LogChannel channel) {
        this.channel = channel;
    }

    public void log(String message) {
        channel.write(message);
    }

    public void setChannel(LogChannel channel) {
        this.channel = channel;
    }
}
