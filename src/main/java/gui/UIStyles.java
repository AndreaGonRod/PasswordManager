package gui;
import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import static java.awt.Color.*;

public class UIStyles {

    public Font titleFont = new Font("Arial", Font.BOLD,26);
    public Font textFieldFont = new Font("Arial", Font.PLAIN, 16);
    public Font labelFont = new Font("Arial", Font.PLAIN,16);
    public Font buttonFont = new Font("Arial", Font.BOLD,16);
    public Font passwordFieldFont = new Font("Monospaced", Font.PLAIN, 28);

    public Color burgundyColor = new Color(102,0,51);
    public Color labelColor = DARK_GRAY;
    public Color darkWhiteColor = new Color(250,250,250);

    Border fieldBorder = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(LIGHT_GRAY,1,true),
            BorderFactory.createEmptyBorder(0,5,0,0)
            );

    Dimension buttonSize = new Dimension(120,50);

    public JButton createButton(String text){
        JButton button = new JButton(text);
        button.setFont(buttonFont);
        button.setForeground(darkWhiteColor);
        button.setBackground(burgundyColor);
        button.setPreferredSize(buttonSize);
        return button;
    }

    public JTextField createTextField(String text, int columns, Font font, Dimension size) {
        JTextField field = new JTextField(columns);
        if (text != null) field.setText(text);
        field.setForeground(labelColor);
        field.setFont(font);
        field.setPreferredSize(size);
        field.setBackground(darkWhiteColor);
        field.setBorder(fieldBorder);

        return field;
    }

    public JLabel createLabel(String text){
        JLabel label = new JLabel(text);
        label.setFont(labelFont);
        label.setForeground(labelColor);
        return label;
    }

    public JLabel createTitle(String text){
        JLabel title = new JLabel(text);
        title.setFont(titleFont);
        title.setForeground(burgundyColor);
        return title;
    }
}
