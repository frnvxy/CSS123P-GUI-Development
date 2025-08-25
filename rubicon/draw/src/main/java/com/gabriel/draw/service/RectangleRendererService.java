package com.gabriel.draw.service;

import com.gabriel.draw.model.Rectangle;
import com.gabriel.drawfx.service.RendererService;
import com.gabriel.drawfx.model.Shape;
import java.awt.*;

public class RectangleRendererService implements RendererService {

    @Override
    public void render(Graphics g, Shape shape, boolean xor) {
        if (shape instanceof Rectangle) {
            Rectangle rectangle = (Rectangle) shape;
            //  g.setColor(shape.getColor());
            // g.setXORMode(shape.getColor());

            // To show the color
            if (xor) {
                g.setXORMode(((Graphics2D) g).getBackground());
                g.setColor(shape.getColor());
            } else {
                g.setPaintMode();
                g.setColor(shape.getColor());
            }

            int x = Math.min(rectangle.getLocation().x, rectangle.getEnd().x);
            int y = Math.min(rectangle.getLocation().y, rectangle.getEnd().y);
            int width = Math.abs(rectangle.getEnd().x - rectangle.getLocation().x);
            int height = Math.abs(rectangle.getEnd().y - rectangle.getLocation().y);

            g.drawRect(x, y, width, height);
        }
    }
}