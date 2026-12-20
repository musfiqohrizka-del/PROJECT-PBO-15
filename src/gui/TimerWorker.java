package gui;

import java.util.List;
import java.util.function.Consumer;
import javax.swing.SwingWorker;


public class TimerWorker extends SwingWorker<Void, Integer> {
    private final int detik;
    private final Consumer<Integer> onTick;
    private final Runnable onHabis;

    public TimerWorker(int detik, Consumer<Integer> onTick, Runnable onHabis) {
        this.detik = detik;
        this.onTick = onTick;
        this.onHabis = onHabis;
    }

    @Override
    protected Void doInBackground() {         
        for (int sisa = detik; sisa >= 0 && !isCancelled(); sisa--) {
            publish(sisa);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                return null;
            }
        }
        return null;
    }

    @Override
    protected void process(List<Integer> chunks) {   
        onTick.accept(chunks.get(chunks.size() - 1));
    }

    @Override
    protected void done() {
        if (!isCancelled()) onHabis.run();
    }
}
