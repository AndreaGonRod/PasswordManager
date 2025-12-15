package gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class FormPanel extends JPanel {

    private final JTextField PLATFORM_FIELD, EMAIL_FIELD, USERNAME_FIELD;
    private final JButton SAVE_BUTTON;

    public FormPanel() {

        UIStyles ui = new UIStyles();

        setLayout(new GridLayout(4,1));
        setPreferredSize(new Dimension(600,350));
        setAlignmentX(Component.CENTER_ALIGNMENT);


        Dimension fieldSize = new Dimension(600,40);

            JPanel platformPanel = new JPanel();
                platformPanel.setLayout(new BoxLayout(platformPanel, BoxLayout.Y_AXIS));
                platformPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
                platformPanel.setBorder(new EmptyBorder(10,10,10,0));
                JLabel platformLabel = ui.createLabel("Plataforma (*)");
                    platformLabel.setBorder(new EmptyBorder(0,0,10,0));
                    platformLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
                PLATFORM_FIELD = ui.createTextField("",15,ui.textFieldFont,null);
                    PLATFORM_FIELD.setMaximumSize(fieldSize);
                    PLATFORM_FIELD.setPreferredSize(fieldSize);
                    PLATFORM_FIELD.setEditable(true);
                    PLATFORM_FIELD.setFocusable(true);
                    PLATFORM_FIELD.setAlignmentX(Component.LEFT_ALIGNMENT);
                platformPanel.add(platformLabel);
                platformPanel.add(PLATFORM_FIELD);

            JPanel emailPanel = new JPanel();
                emailPanel.setLayout(new BoxLayout(emailPanel,BoxLayout.Y_AXIS));
                emailPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
                emailPanel.setBorder(new EmptyBorder(10,10,10,0));
                JLabel emailLabel = ui.createLabel("E-mail (*)");
                    emailLabel.setBorder(new EmptyBorder(0,0,10,0));
                    emailLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
                EMAIL_FIELD = ui.createTextField("",15,ui.textFieldFont,null);
                    EMAIL_FIELD.setMaximumSize(fieldSize);
                    EMAIL_FIELD.setPreferredSize(fieldSize);
                    EMAIL_FIELD.setEditable(true);
                    EMAIL_FIELD.setFocusable(true);
                    EMAIL_FIELD.setAlignmentX(Component.LEFT_ALIGNMENT);
            emailPanel.add(emailLabel);
            emailPanel.add(EMAIL_FIELD);

            JPanel usernamePanel = new JPanel();
                usernamePanel.setLayout(new BoxLayout(usernamePanel,BoxLayout.Y_AXIS));
                usernamePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
                usernamePanel.setBorder(new EmptyBorder(10,10,10,0));
                JLabel usernameLabel = ui.createLabel("Nombre de usuario");
                    usernameLabel.setBorder(new EmptyBorder(0,0,10,0));
                    usernameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
                USERNAME_FIELD = ui.createTextField("",15,ui.textFieldFont,null);
                    USERNAME_FIELD.setMaximumSize(fieldSize);
                    USERNAME_FIELD.setPreferredSize(fieldSize);
                    USERNAME_FIELD.setEditable(true);
                    USERNAME_FIELD.setFocusable(true);
                    USERNAME_FIELD.setAlignmentX(Component.LEFT_ALIGNMENT);
            usernamePanel.add(usernameLabel);
            usernamePanel.add(USERNAME_FIELD);

            JPanel savePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0)); // FlowLayout centrado
                savePanel.setBorder(new EmptyBorder(10, 0, 10, 0)); // márgenes arriba y abajo
                SAVE_BUTTON = ui.createButton("GUARDAR");
            savePanel.add(SAVE_BUTTON);

        add(platformPanel);
        add(emailPanel);
        add(usernamePanel);
        add(savePanel);
    }

    // GETTERS
    public JTextField getPlatformField() { return PLATFORM_FIELD; }
    public JTextField getEmailField() { return EMAIL_FIELD; }
    public JTextField getUsernameField() { return USERNAME_FIELD; }
    public JButton getSaveButton() { return SAVE_BUTTON; }
}
