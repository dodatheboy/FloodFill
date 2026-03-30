import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;

public class FloodFillPanel extends JPanel {
    private BufferedImage imagem;

    public FloodFillPanel(BufferedImage imagem) {
        this.imagem = imagem;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.drawImage(imagem, 0, 0, this);
    }

    public void setImagem(BufferedImage imagem) {
        this.imagem = imagem;
        repaint();
    }
}
