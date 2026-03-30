import javax.imageio.*;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.metadata.IIOMetadataNode;
import javax.imageio.stream.ImageOutputStream;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class GifGenerator {
    public static void salvarComoGIF(List<BufferedImage> frames, String outputPath, int delay) throws IOException {
        try (ImageOutputStream output = ImageIO.createImageOutputStream(new File(outputPath))) {
            ImageWriter writer = ImageIO.getImageWritersBySuffix("gif").next();
            ImageWriteParam params = writer.getDefaultWriteParam();
            ImageTypeSpecifier type = ImageTypeSpecifier.createFromBufferedImageType(BufferedImage.TYPE_INT_ARGB);

            IIOMetadata metadata = writer.getDefaultImageMetadata(type, params);
            String metaFormat = "javax_imageio_gif_image_1.0";
            IIOMetadataNode root = (IIOMetadataNode) metadata.getAsTree(metaFormat);
            IIOMetadataNode graphicsControl = getNode(root, "GraphicControlExtension");
            graphicsControl.setAttribute("disposalMethod", "none");
            graphicsControl.setAttribute("userInputFlag", "FALSE");
            graphicsControl.setAttribute("transparentColorFlag", "FALSE");
            graphicsControl.setAttribute("delayTime", String.valueOf(delay / 10));
            graphicsControl.setAttribute("transparentColorIndex", "0");

            IIOMetadataNode appExtensions = getNode(root, "ApplicationExtensions");
            IIOMetadataNode child = new IIOMetadataNode("ApplicationExtension");
            child.setAttribute("applicationID", "NETSCAPE");
            child.setAttribute("authenticationCode", "2.0");
            child.setUserObject(new byte[]{0x1, (byte) 0, 0x0}); // Loop infinito
            appExtensions.appendChild(child);
            metadata.setFromTree(metaFormat, root);

            writer.setOutput(output);
            writer.prepareWriteSequence(null);

            for (BufferedImage frame : frames) {
                writer.writeToSequence(new IIOImage(frame, null, metadata), params);
            }

            writer.endWriteSequence();
        }
    }

    private static IIOMetadataNode getNode(IIOMetadataNode root, String nodeName) {
        int nNodes = root.getLength();
        for (int i = 0; i < nNodes; i++) {
            if (root.item(i).getNodeName().equalsIgnoreCase(nodeName)) {
                return (IIOMetadataNode) root.item(i);
            }
        }
        IIOMetadataNode node = new IIOMetadataNode(nodeName);
        root.appendChild(node);
        return node;
    }
}