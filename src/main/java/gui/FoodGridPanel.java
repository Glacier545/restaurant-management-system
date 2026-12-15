package gui;

import models.Food;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.function.Consumer;

public class FoodGridPanel extends JPanel {
    private static final Color BACKGROUND = new Color(0xF3F4F6);

    public FoodGridPanel(List<Food> foods, Consumer<Food> onAdd) {
        setLayout(new BorderLayout());
        setBackground(BACKGROUND);

        JPanel grid = new JPanel(new GridLayout(0, 3, 16, 16));
        grid.setBackground(BACKGROUND);
        grid.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        for (Food food : foods) {
            grid.add(new FoodCard(food, onAdd));
        }

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(BACKGROUND);
        wrapper.add(grid, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(wrapper);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(BACKGROUND);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        add(scroll, BorderLayout.CENTER);
    }
}
