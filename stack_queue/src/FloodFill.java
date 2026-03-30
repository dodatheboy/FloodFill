import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import javax.imageio.ImageIO;

public class FloodFill {
    private BufferedImage imagem;
    private int largura;
    private int altura;
    private List<BufferedImage> frames;

    public FloodFill(BufferedImage imagem) {
        this.imagem = imagem;
        this.largura = imagem.getWidth();
        this.altura = imagem.getHeight();
        this.frames = new ArrayList<>();
        this.frames.add(deepCopy(imagem));
    }


    public void aplicarFloodFill(int x, int y, int novaCor, boolean usarstack, String prefixo) throws IOException {
        int corOriginal = imagem.getRGB(x, y);
        if (corOriginal == novaCor) {
            return;
        }

        int contador = 0;
        if (usarstack) {
            Stack<Pixel> stack = new Stack<>(largura * altura);
            stack.push(new Pixel(x, y));

            while (!stack.isEmpty()) {
                Pixel pixel = stack.pop();
                int px = pixel.getX();
                int py = pixel.getY();

                if (px < 0 || px >= largura || py < 0 || py >= altura) {
                    continue;
                }

                if (imagem.getRGB(px, py) == corOriginal) {
                    imagem.setRGB(px, py, novaCor);

                    // Salva a imagem a cada 100 pixels modificados
                    if (contador++ % 10000 == 0) {
                        ImageIO.write(imagem, "png", new File(prefixo + "_passo_" + contador + ".png"));
                        frames.add(deepCopy(imagem));
                    }

                    // Adiciona os 4 vizinhos
                    stack.push(new Pixel(px + 1, py));
                    stack.push(new Pixel(px - 1, py));
                    stack.push(new Pixel(px, py + 1));
                    stack.push(new Pixel(px, py - 1));
                }
            }
        } else {
            Queue<Pixel> queue = new Queue<>(largura * altura);
            queue.enqueue(new Pixel(x, y));

            while (!queue.isEmpty()) {
                Pixel pixel = queue.dequeue();
                int px = pixel.getX();
                int py = pixel.getY();

                if (px < 0 || px >= largura || py < 0 || py >= altura) {
                    continue;
                }

                if (imagem.getRGB(px, py) == corOriginal) {
                    imagem.setRGB(px, py, novaCor);

                    // Salva a imagem a cada 100 pixels modificados
                    if (contador++ % 10000 == 0) {
                        ImageIO.write(imagem, "png", new File(prefixo + "_passo_" + contador + ".png"));
                        frames.add(deepCopy(imagem));
                    }

                    // Adiciona os 4 vizinhos
                    queue.enqueue(new Pixel(px + 1, py));
                    queue.enqueue(new Pixel(px - 1, py));
                    queue.enqueue(new Pixel(px, py + 1));
                    queue.enqueue(new Pixel(px, py - 1));
                }
            }
        }
    }
    private BufferedImage deepCopy(BufferedImage bi) {
        BufferedImage copy = new BufferedImage(bi.getWidth(), bi.getHeight(), bi.getType());
        copy.setData(bi.getData());
        return copy;
    }

    public List<BufferedImage> getFrames() {
        return frames;
    }
}
