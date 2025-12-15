package gui;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class GeneratorPanel extends JPanel {

    private final JTextField LENGTH_FIELD,PASSWORD_FIELD;
    private final JSlider LENGTH_SLIDER;
    private final JButton GENERATE_BUTTON,SHOW_BUTTON,COPY_BUTTON;

    public GeneratorPanel(){

        UIStyles ui = new UIStyles();

        setLayout(new BoxLayout(this,BoxLayout.Y_AXIS));
        //setPreferredSize(new Dimension(600,350));

            JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

                JLabel title = ui.createTitle("CONTRASEÑA SEGURA");

            titlePanel.add(title);
            titlePanel.setAlignmentX(Component.CENTER_ALIGNMENT);

            JPanel lengthPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,10,0));
                JLabel length = ui.createLabel("Seleccione la longitud deseada: ");

                LENGTH_FIELD = ui.createTextField("12", 2, ui.textFieldFont, new Dimension(50,25));
                    LENGTH_FIELD.setCursor(null);
                    LENGTH_FIELD.setEditable(false);
                    LENGTH_FIELD.setFocusable(false);
                    LENGTH_FIELD.getCaret().setBlinkRate(0);
                    LENGTH_FIELD.getCaret().setVisible(false);

                LENGTH_SLIDER = new JSlider(6,30,12);
                    LENGTH_SLIDER.setBackground(ui.burgundyColor);
                    LENGTH_SLIDER.setForeground(ui.burgundyColor);
                    LENGTH_SLIDER.setPaintTrack(true);

            lengthPanel.add(length);
            lengthPanel.add(LENGTH_FIELD);
            lengthPanel.add(LENGTH_SLIDER);

            JPanel generatePanel = new JPanel();
                GENERATE_BUTTON = ui.createButton("GENERAR");
            generatePanel.add(GENERATE_BUTTON);


            JPanel passwordFieldPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
                PASSWORD_FIELD = ui.createTextField("", 0, ui.passwordFieldFont, new Dimension(600,60));
                    PASSWORD_FIELD.setHorizontalAlignment(JTextField.CENTER);
                    PASSWORD_FIELD.setCursor(null);
                    PASSWORD_FIELD.setEditable(false);
                    PASSWORD_FIELD.setFocusable(false);
                    PASSWORD_FIELD.getCaret().setBlinkRate(0);
                    PASSWORD_FIELD.getCaret().setVisible(false);
            passwordFieldPanel.add(PASSWORD_FIELD);

            JPanel showCopyPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,20,0));
                JPanel showPanel = new JPanel();
                    SHOW_BUTTON = ui.createButton("MOSTRAR");
                showPanel.add(SHOW_BUTTON);
                JPanel copyPasswordPanel = new JPanel();
                    COPY_BUTTON = ui.createButton("COPIAR");
                copyPasswordPanel.add(COPY_BUTTON);

            showCopyPanel.add(showPanel);
            showCopyPanel.add(copyPasswordPanel);

            showCopyPanel.setBorder(new EmptyBorder(0,0,10,0));

        add(titlePanel);
        add(lengthPanel);
        add(generatePanel);
        add(passwordFieldPanel);
        add(showCopyPanel);
    }



    // GETTERS
    public JTextField getLengthField() {
        return LENGTH_FIELD;
    }
    public JButton getGenerateButton() {
        return GENERATE_BUTTON;
    }
    public JTextField getPasswordField() {
        return PASSWORD_FIELD;
    }
    public JButton getShowButton() {
        return SHOW_BUTTON;
    }
    public JButton getCopyButton() {
        return COPY_BUTTON;
    }
    public JSlider getLengthSlider() {
        return LENGTH_SLIDER;
    }
}

