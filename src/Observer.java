/*
 * Observer Pattern - Observer
 * Every concrete observer keeps a reference to the subject (GameStats)
 * and is updated automatically when the statistics change.
 */
public abstract class Observer {

    protected GameStats subject;

    public abstract void update();
}
