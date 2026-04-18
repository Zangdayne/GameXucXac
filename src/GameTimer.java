import javax.swing.Timer;
import java.awt.event.ActionListener;

public class GameTimer {
    private Timer timer;
    private int remainingSeconds;
    private TickListener tickListener;
    private ActionListener finishListener;

    
    public interface TickListener {
        void onTick(int secondsLeft);
    }

    public GameTimer(TickListener tick, ActionListener finish) {
        this.tickListener = tick;
        this.finishListener = finish;

       
        timer = new Timer(1000, e -> {
            remainingSeconds--;
            if (remainingSeconds > 0) {
                tickListener.onTick(remainingSeconds); 
            } else {
                timer.stop();
                finishListener.actionPerformed(e); 
            }
        });
    }

    public void start(int seconds) {
        this.remainingSeconds = seconds;
        tickListener.onTick(remainingSeconds); 
        timer.start();
    }
}