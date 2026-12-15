package gui;

import models.Food;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.function.Consumer;

public class FoodCard extends JPanel {
    public static final int IMG_W = 220;
    public static final int IMG_H = 150;

    private static final int ARC = 24;
    private static final Color ACCENT = new Color(0xF97316);
    private static final Color BORDER = new Color(0xE5E7EB);

    private final Food food;
    private boolean hover = false;

    public FoodCard(Food food, Consumer<Food> onAdd) {
        this.food = food;

        setOpaque(false);
        setLayout(new BorderLayout(0, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 12, 10));
        setPreferredSize(new Dimension(IMG_W + 20, 270));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel photo = new JLabel(ImageLoader.load(food.getImagePath(), IMG_W, IMG_H, food.getFoodName()));
        add(photo, BorderLayout.NORTH);

        JLabel name = new JLabel(food.getFoodName());
        name.setFont(name.getFont().deriveFont(Font.BOLD, 16f));

        JLabel price = new JLabel(String.format("PHP %.2f", food.getPrice()));
        price.setFont(price.getFont().deriveFont(Font.PLAIN, 14f));
        price.setForeground(new Color(0x6B7280));

        JPanel text = new JPanel();
        text.setOpaque(false);
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
        text.add(name);
        text.add(Box.createVerticalStrut(2));
        text.add(price);
        add(text, BorderLayout.CENTER);

        JButton addButton = new JButton("+ Add");
        addButton.setFocusPainted(false);
        addButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        addButton.putClientProperty("FlatLaf.style",
                "arc: 999; background: #F97316; foreground: #FFFFFF; borderWidth: 0; focusWidth: 0");
        addButton.addActionListener(e -> onAdd.accept(food));
        add(addButton, BorderLayout.SOUTH);

        MouseAdapter hoverListener = new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { setHover(true); }
            @Override public void mouseExited(MouseEvent e) {
                Point p = SwingUtilities.convertPoint((Component) e.getSource(), e.getPoint(), FoodCard.this);
                setHover(FoodCard.this.contains(p));
            }
        };
        installHover(this, hoverListener);

        MouseAdapter clickListener = new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) { onAdd.accept(food); }
        };
        addMouseListener(clickListener);
        photo.addMouseListener(clickListener);
        text.addMouseListener(clickListener);
        name.addMouseListener(clickListener);
        price.addMouseListener(clickListener);
    }

    private void installHover(Component c, MouseAdapter listener) {
        c.addMouseListener(listener);
        if (c instanceof Container) {
            for (Component child : ((Container) c).getComponents()) {
                installHover(child, listener);
            }
        }
    }

    private void setHover(boolean value) {
        if (hover != value) {
            hover = value;
            repaint();
        }
    }

    public Food getFood() { return food; }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth() - 1;
        int h = getHeight() - 1;

        g2.setColor(Color.WHITE);
        g2.fillRoundRect(0, 0, w, h, ARC, ARC);

        g2.setColor(hover ? ACCENT : BORDER);
        g2.setStroke(new BasicStroke(hover ? 2f : 1f));
        g2.drawRoundRect(0, 0, w, h, ARC, ARC);

        g2.dispose();
        super.paintComponent(g);
    }
}
