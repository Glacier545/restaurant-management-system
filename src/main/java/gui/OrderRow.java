/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import models.Food;
import models.OrderItem;
 
import javax.swing.*;
import java.awt.*;
 

/**
 *
 * @author shncb
 */
public class OrderRow extends JPanel {
    private static final int ROW_HEIGHT = 68;
    private static final int THUMB = 48;
 
    public OrderRow(OrderItem item, Runnable onPlus, Runnable onMinus, Runnable onRemove) {
        Food food = item.getFood();
 
        setLayout(new BorderLayout(10, 0));
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(0xE5E7EB)),
                BorderFactory.createEmptyBorder(8, 4, 8, 4)));
 
        // fixed height so BoxLayout doesn't stretch the row; width is free
        setPreferredSize(new Dimension(300, ROW_HEIGHT));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, ROW_HEIGHT));
 
        // WEST: thumbnail
        JLabel thumb = new JLabel(ImageLoader.load(food.getImagePath(), THUMB, THUMB, food.getFoodName()));
        add(thumb, BorderLayout.WEST);
 
        // CENTER: name + subtotal
        JLabel name = new JLabel(food.getFoodName());
        name.setFont(name.getFont().deriveFont(Font.BOLD, 14f));
 
        JLabel subtotal = new JLabel(String.format("PHP %.2f", item.getItemPriceTotal()));
        subtotal.setFont(subtotal.getFont().deriveFont(Font.PLAIN, 12f));
        subtotal.setForeground(new Color(0x6B7280));
 
        JPanel text = new JPanel();
        text.setOpaque(false);
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
        text.add(Box.createVerticalGlue());
        text.add(name);
        text.add(subtotal);
        text.add(Box.createVerticalGlue());
        add(text, BorderLayout.CENTER);
 
        // EAST: - qty + x
        JLabel qty = new JLabel(String.valueOf(item.getQuantity()), SwingConstants.CENTER);
        qty.setFont(qty.getFont().deriveFont(Font.BOLD, 14f));
        qty.setPreferredSize(new Dimension(26, 30));
 
        JButton remove = smallButton("\u00D7", onRemove);
        remove.setForeground(new Color(0xDC2626));
 
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 0));
        controls.setOpaque(false);
        controls.add(smallButton("\u2212", onMinus));
        controls.add(qty);
        controls.add(smallButton("+", onPlus));
        controls.add(remove);
        add(controls, BorderLayout.EAST);
    }
 
    private JButton smallButton(String text, Runnable action) {
        JButton b = new JButton(text);
        b.setMargin(new Insets(0, 0, 0, 0));
        b.setPreferredSize(new Dimension(30, 30));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.putClientProperty("FlatLaf.style", "arc: 999");
        b.addActionListener(e -> action.run());
        return b;
    }
}
