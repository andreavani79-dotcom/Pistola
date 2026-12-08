import javax.microedition.midlet.*;
import javax.microedition.lcdui.*;
import javax.microedition.media.Manager;

public class Pistola extends MIDlet {
    private PistolaCanvas canvas;

    public void startApp() {
        if (canvas == null) {
            canvas = new PistolaCanvas();
        }
        Display.getDisplay(this).setCurrent(canvas);
    }

    public void pauseApp() {}
    public void destroyApp(boolean unconditional) {}

    class PistolaCanvas extends Canvas implements Runnable {
        private int colpi = 7;
        private final int MAX_COLPI = 7;
        private boolean sparoInCorso = false;
        private String messaggio = "PREMI 5 PER SPARARE";

        public PistolaCanvas() {
            setFullScreenMode(true);
        }

        protected void keyPressed(int keyCode) {
            if (keyCode == KEY_NUM5 || getGameAction(keyCode) == FIRE) {
                if (colpi > 0) {
                    colpi--;
                    sparoInCorso = true;
                    messaggio = "BANG!!";
                    try { Manager.playTone(60, 100, 100); } catch (Exception e) {}
                    Display.getDisplay(Pistola.this).vibrate(150);
                    repaint();
                    new Thread(this).start();
                } else {
                    messaggio = "SCARICA! PREMI 0";
                    try { Manager.playTone(40, 80, 100); } catch (Exception e) {}
                    repaint();
                }
            }
            else if (keyCode == KEY_NUM0 || keyCode == KEY_STAR || keyCode == KEY_POUND) {
                colpi = MAX_COLPI;
                messaggio = "RICARICATA!";
                try { Manager.playTone(80, 120, 100); } catch (Exception e) {}
                repaint();
            }
        }

        public void run() {
            try { Thread.sleep(120); } catch (Exception e) {}
            sparoInCorso = false;
            messaggio = (colpi == 0) ? "SCARICA! PREMI 0" : "PREMI 5 PER SPARARE";
            repaint();
        }

        protected void paint(Graphics g) {
            int w = getWidth();
            int h = getHeight();

            g.setColor(sparoInCorso ? 0xFFFFFF : 0x111111);
            g.fillRect(0, 0, w, h);

            int rinculo = sparoInCorso ? 15 : 0;
            int cx = w / 2 - 40 + rinculo;
            int cy = h / 2 - 20 - (rinculo / 2);

            g.setColor(0x777777);
            g.fillRect(cx, cy, 90, 28);
            g.setColor(0x444444);
            g.fillRect(cx, cy + 20, 90, 8);

            g.setColor(0x222222);
            g.fillRect(cx + 60, cy + 28, 26, 55);

            if (sparoInCorso) {
                g.setColor(0xFFAA00);
                g.fillArc(cx - 35, cy - 10, 40, 45, 0, 360);
                g.setColor(0xFF0000);
                g.fillArc(cx - 25, cy - 2, 25, 30, 0, 360);
            }

            g.setColor(sparoInCorso ? 0x000000 : 0xFFFF00);
            g.drawString(messaggio, w / 2, 20, Graphics.HCENTER | Graphics.TOP);

            g.setColor(sparoInCorso ? 0x000000 : 0xFFFFFF);
            g.drawString("COLPI: " + colpi + " / " + MAX_COLPI, w / 2, h - 55, Graphics.HCENTER | Graphics.TOP);
            
            for (int i = 0; i < MAX_COLPI; i++) {
                g.setColor(i < colpi ? 0xFFCC00 : 0x444444);
                g.fillRect(35 + (i * 25), h - 30, 12, 20);
            }
        }
    }
}
