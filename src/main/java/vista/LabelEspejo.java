package vista;

import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JLabel;

public class LabelEspejo extends JLabel {

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.translate(getWidth(), 0);
        g2.scale(-1, 1);
        super.paintComponent(g2);
        g2.dispose();
    }
}