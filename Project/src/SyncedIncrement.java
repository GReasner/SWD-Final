/**
 * Thread-safe counter utility class used to track counts across multiple threads.
 * <p>
 * This class provides synchronized methods to safely increment and retrieve
 * the current count value in a concurrent environment.
 */
public class SyncedIncrement {

    /** The internal counter value. */
    private int count;
    private int initCount;
    /**
     * Constructs a new SyncedIncrement object with an initial count of zero.
     */
    public SyncedIncrement(){
        this.count = 0;
        this.initCount = 0;
    }

    public SyncedIncrement(int start){
        this.count = start;
        this.initCount = start;
    }

    /**
     * Increments the counter by one in a thread-safe manner.
     */
    public synchronized void increment(){
        count++;
    }

    /**
     * Retrieves the current value of the counter in a thread-safe manner.
     *
     * @return the current count value
     */
    public synchronized int getCount(){
        return this.count;
    }

    public synchronized void resetCount(){
        count = initCount;
    }
}

