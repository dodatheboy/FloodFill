import javax.swing.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                System.out.println("Diretório de trabalho: " + System.getProperty("user.dir"));

                // Verifica se o arquivo existe
                File file = new File("entrada.png");
                if (!file.exists()) {
                    System.err.println("Arquivo não encontrado: " + file.getAbsolutePath());
                    return;
                }

                BufferedImage imagemOriginal = ImageIO.read(new File("entrada.png"));

                JFrame frame = new JFrame("Flood Fill Animation");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(imagemOriginal.getWidth(), imagemOriginal.getHeight());

                FloodFillPanel panel = new FloodFillPanel(imagemOriginal);
                frame.add(panel);
                frame.setVisible(true);

                // Cria uma cópia da imagem para o FloodFill
                BufferedImage imagem = deepCopy(imagemOriginal);

                FloodFill floodFill = new FloodFill(imagem);

                // Executa o FloodFill em segundo plano
                new SwingWorker<Void, BufferedImage>() {
                    @Override
                    protected Void doInBackground() throws Exception {
                        floodFill.aplicarFloodFill(250, 1000, 0xFFFF00FF, false,"saida");
                        return null;
                    }
                    @Override
                    protected void process(List<BufferedImage> chunks) {
                        for (BufferedImage frame : chunks) {
                            panel.setImagem(frame);
                            try {
                                Thread.sleep(10); // Controla a velocidade da animação
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                    }

                    @Override
                    protected void done() {
                        try {
                            // Gera o GIF ao final
                            GifGenerator.salvarComoGIF(floodFill.getFrames(), "flood_fill.gif", 50);
                            System.out.println("GIF gerado com sucesso!");
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }.execute();

            } catch (IOException e) {
                e.printStackTrace();
            }
        });
    }

    private static BufferedImage deepCopy(BufferedImage bi) {
        BufferedImage copy = new BufferedImage(bi.getWidth(), bi.getHeight(), bi.getType());
        copy.setData(bi.getData());
        return copy;
    }
}

