package wordle.observers;

public interface Observer {
    public void notifyEvent(GameEvent gameEvent, String eventMessage);
}
