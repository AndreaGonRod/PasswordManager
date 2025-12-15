package gui;

import controller.PasswordActionManager;
import model.PasswordRecord;

import javax.swing.*;
import java.util.ArrayList;

public class PasswordFrame extends JFrame {

    private final MainPanel mainPanel;
    private final ArrayList<PasswordRecord> recordsList;

    public PasswordFrame() {
        super("PASSWORD RECORD");

        // Lista de registros
        recordsList = new ArrayList<>();

        // Panel principal que contiene GeneratorPanel, FormPanel y RecordPanel
        mainPanel = new MainPanel();
        add(mainPanel);

        // Configuración del frame
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack(); // Ajusta automáticamente el tamaño a los paneles
        setLocationRelativeTo(null); // Centra en pantalla
        setVisible(true);

        // Controlador
        PasswordActionManager manager = new PasswordActionManager(mainPanel, recordsList);

        // Listeners GeneratorPanel
        mainPanel.getGeneratorPanel().getGenerateButton().addActionListener(manager);
        mainPanel.getGeneratorPanel().getShowButton().addActionListener(manager);
        mainPanel.getGeneratorPanel().getCopyButton().addActionListener(manager);

        // Listener FormPanel
        mainPanel.getFormPanel().getSaveButton().addActionListener(manager);

        // Slider ↔ TextField
        mainPanel.getGeneratorPanel().getLengthSlider().addChangeListener(e -> {
            int value = mainPanel.getGeneratorPanel().getLengthSlider().getValue();
            if (!mainPanel.getGeneratorPanel().getLengthField().getText().equals(String.valueOf(value))) {
                mainPanel.getGeneratorPanel().getLengthField().setText(String.valueOf(value));
            }
        });

        mainPanel.getGeneratorPanel().getLengthField().getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            private void updateSlider() {
                try {
                    int value = Integer.parseInt(mainPanel.getGeneratorPanel().getLengthField().getText());
                    if (value >= mainPanel.getGeneratorPanel().getLengthSlider().getMinimum() &&
                            value <= mainPanel.getGeneratorPanel().getLengthSlider().getMaximum()) {
                        if (mainPanel.getGeneratorPanel().getLengthSlider().getValue() != value) {
                            mainPanel.getGeneratorPanel().getLengthSlider().setValue(value);
                        }
                    }
                } catch (NumberFormatException ignored) {}
            }

            @Override public void insertUpdate(javax.swing.event.DocumentEvent e) { updateSlider(); }
            @Override public void removeUpdate(javax.swing.event.DocumentEvent e) { updateSlider(); }
            @Override public void changedUpdate(javax.swing.event.DocumentEvent e) { updateSlider(); }
        });
    }

    public MainPanel getMainPanel() {
        return mainPanel;
    }
}
