package model.event;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class LibraryEvent {

    private final EventType type;
    private final String memberName;
    private final String itemTitle;
    private final String message;
    private final LocalDateTime timestamp;

    public LibraryEvent(EventType type, String memberName, String itemTitle, String message) {
        this.type = type;
        this.memberName = memberName;
        this.itemTitle = itemTitle;
        this.message = message;
        this.timestamp = LocalDateTime.now();    // when it happened
    }

    public EventType getType() {
        return type;
    }

    public String getMemberName() {
        return memberName;
    }

    public String getItemTitle() {
        return itemTitle;
    }

    public String getMessage() {
        return message;
    }

    public String getTimeText() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        return timestamp.format(formatter);
    }
}
