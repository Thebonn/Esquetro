package esquetro;

import dorkbox.systemTray.Menu;
import dorkbox.systemTray.MenuItem;
import dorkbox.systemTray.SystemTray;
import java.awt.Image;
import java.awt.PopupMenu;
import java.awt.TrayIcon;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;

/**
 *
 * @author bonn
 */
public class Esquetro {

    public static boolean linux = System.getProperty("os.name").toLowerCase().contains("linux");
    public static boolean chromaKey = false;
    public static int sleep = 40;

    public static int divisor = 5359;

    public static e E;
    public static java.awt.geom.Area areas[] = new java.awt.geom.Area[32];
    public static ImageIcon icones[] = new ImageIcon[32];

    public static dorkbox.systemTray.SystemTray sytr;

    public static void carregarTudo() {
        System.out.println("carregando");

        for (int i = 1; i < 31; i += 1) {
            try {

                String loc = "/esquetro/frames/frame_" + String.format("%04d", i) + ".png";
                javax.swing.ImageIcon icone = new ImageIcon(Esquetro.class.getResource(loc));

                if (linux) { //carregar setup especial para pegar transparencia no linux

                    java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(
                            icone.getIconWidth(), icone.getIconHeight(), java.awt.image.BufferedImage.TYPE_INT_ARGB
                    );
                    java.awt.Graphics g = img.createGraphics();
                    icone.paintIcon(null, g, 0, 0);
                    g.dispose();

                    java.awt.geom.Area areaJanela = new java.awt.geom.Area();
                    java.awt.Rectangle rect = new java.awt.Rectangle();

                    for (int y = 0; y < img.getHeight(); y++) {
                        for (int x = 0; x < img.getWidth(); x++) {

                            int alpha = (img.getRGB(x, y) >> 24) & 0xFF;

                            if (alpha > 0) {
                                rect.setBounds(x, y, 1, 1);
                                areaJanela.add(new java.awt.geom.Area(rect));
                            }
                        }

                    }
//                areas.add(areaJanela);
                    areas[i] = areaJanela;
                }
                icones[i] = icone;
//                icones.add(icone);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        System.out.println("carregado!!!");

    }

    public static void criarIconeDeBandeja() {

        System.out.println("criando icone de bandeja [ignore essas mensagens abaixo esse projeto ta em ant e nao em maven entao tive q fazer um fatjar que feio que feio]");

        try {
            Image icone = new ImageIcon(Esquetro.class.getResource("/esquetro/icone.png")).getImage().getScaledInstance(50, 50, Image.SCALE_FAST);

            
            ActionListener acli = new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    new Config().setVisible(true);
                }
            };
            
            if (linux) {

                sytr = dorkbox.systemTray.SystemTray.get("Esquetro");
                SystemTray.FORCE_TRAY_TYPE = SystemTray.TrayType.Awt;
                SystemTray.DEBUG = true;

                if (sytr == null) {
                    throw new RuntimeException("nao deu pra carregá");
                }

                sytr.setImage(icone);
                sytr.setTooltip("oi");
                sytr.setStatus("rodando");

                Menu menu = sytr.getMenu();

                MenuItem defaultItem = new MenuItem("abrir configs", acli);

                menu.add(defaultItem);

            } else {
                java.awt.SystemTray a = java.awt.SystemTray.getSystemTray();

                PopupMenu popup = new PopupMenu();

                java.awt.MenuItem mi = new java.awt.MenuItem("abrir configs");
                mi.addActionListener(acli);
                popup.add(mi);

                TrayIcon ti = new TrayIcon(icone, "Esqueleto", popup);
                a.add(ti);
//                ti.setImage(icone);
                ti.setImageAutoSize(true);

            }
            
            System.out.println("icone de bandeja carregado");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static long calcularProx() {
        Long ti = System.currentTimeMillis() / 1000;

        boolean achou = false;

        Long tf = ti;
        while (achou == false) {
            tf++;
            if (tf % divisor == 0) {
                achou = true;
            }
        }

        long t = (tf - ti);

        System.out.println("a prox aparicao acontecera em " + t + " segundos (ou " + (t / 60) + "m)");
        if (sytr != null) {
            sytr.setStatus("rodando: " + t + "s (" + (t / 60) + "m)");
        }

        return t; //obsoleto. nao uso mais, mas vou deixar pq vai q eu preciso sla
    }

    public static void loopPrincipal() {

        E = new e();
        calcularProx();

        new Thread(new Runnable() {

            @Override
            public void run() {
                try {
                    while (true) {
                        Long t = System.currentTimeMillis() / 1000;
                        if (t % divisor == 0) {
                            System.out.println("s");

                            E.correr();
                            calcularProx();
                            Thread.sleep(2000);
                        } else if (t % 30 == 0) {
                            calcularProx();
                            Thread.sleep(300);
                        }
                        Thread.sleep(700);

                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }

            }

        }).start();
        System.out.println("iniciado");

    }

    public static void main(String[] args) {
        System.out.println("oi");
        Esquetro.carregarTudo();
        criarIconeDeBandeja();
        loopPrincipal();

        //isso aqui embaixo para testes:
//        try {
//            E = new e();
//            for (int i = 0; i < 10; i++) {
//                E.correr();
//                Thread.sleep(5000);
//            }
//
//        } catch (Exception e) {
//        }
    }

}
