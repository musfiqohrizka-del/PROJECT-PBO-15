package gui;

import javax.sound.sampled.*;

public class SuaraUtil {
    public static void benar()      { nada(new int[]{659, 880}, new int[]{100, 200}); }
    public static void salah()      { nada(new int[]{260, 180}, new int[]{160, 260}); }
    public static void waktuHabis() { nada(new int[]{440, 349, 262}, new int[]{180, 180, 350}); }

    private static void nada(int[] freq, int[] ms) {
        Thread t = new Thread(() -> {
            try {
                float sr = 44100f;
                AudioFormat af = new AudioFormat(sr, 16, 1, true, false);
                try (SourceDataLine line = AudioSystem.getSourceDataLine(af)) {
                    line.open(af);
                    line.start();
                    for (int i = 0; i < freq.length; i++) {
                        byte[] buf = buatNada(freq[i], ms[i], sr);
                        line.write(buf, 0, buf.length);
                    }
                    line.drain();
                }
            } catch (Exception e) {
            
            }
        });
        t.setDaemon(true);
        t.start();
    }

    private static byte[] buatNada(int hz, int ms, float sr) {
        int n = (int) (sr * ms / 1000);
        byte[] b = new byte[n * 2];
        for (int i = 0; i < n; i++) {
            double env = Math.min(1.0, Math.min(i, n - i) / (sr * 0.01));   // fade in/out
            short s = (short) (Math.sin(2 * Math.PI * hz * i / sr) * 0.4 * env * Short.MAX_VALUE);
            b[2 * i] = (byte) (s & 0xff);
            b[2 * i + 1] = (byte) ((s >> 8) & 0xff);
        }
        return b;
    }
}
