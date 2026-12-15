package gui;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public final class ImageLoader {
    private static final Map<String, ImageIcon> CACHE = new HashMap<>();

    private ImageLoader() {}

    public static ImageIcon load(String path, int w, int h, String fallbackText) {
        String key = path + "@" + w + "x" + h + "@" + fallbackText;
        ImageIcon cached = CACHE.get(key);
        if (cached != null) return cached;

        BufferedImage source = null;
        if (path != null) {
            URL url = ImageLoader.class.getResource(path);
            if (url != null) {
                try {
                    source = ImageIO.read(url);
                } catch (IOException ignored) {

                }
            }
        }

        BufferedImage result = (source == null)
                ? placeholder(w, h, fallbackText)
                : coverScale(source, w, h);

        ImageIcon icon = new ImageIcon(result);
        CACHE.put(key, icon);
        return icon;
    }

    private static BufferedImage coverScale(BufferedImage src, int w, int h) {
        double scale = Math.max((double) w / src.getWidth(), (double) h / src.getHeight());
        int sw = (int) Math.ceil(src.getWidth() * scale);
        int sh = (int) Math.ceil(src.getHeight() * scale);

        BufferedImage out = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = out.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g.drawImage(src, (w - sw) / 2, (h - sh) / 2, sw, sh, null);
        g.dispose();
        return out;
    }

    private static BufferedImage placeholder(int w, int h, String text) {
        BufferedImage out = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = out.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int hue = Math.abs((text == null ? 0 : text.hashCode()) % 40);
        Color c1 = new Color(0xFDE7D3);
        Color c2 = Color.getHSBColor((20 + hue) / 360f, 0.30f, 0.98f);
        g.setPaint(new GradientPaint(0, 0, c1, w, h, c2));
        g.fillRect(0, 0, w, h);

        String letter = (text == null || text.isEmpty()) ? "?" : text.substring(0, 1).toUpperCase();
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, h / 2));
        g.setColor(new Color(249, 115, 22, 150));
        FontMetrics fm = g.getFontMetrics();
        int x = (w - fm.stringWidth(letter)) / 2;
        int y = (h - fm.getHeight()) / 2 + fm.getAscent();
        g.drawString(letter, x, y);
        g.dispose();
        return out;
    }
}
