package gui;

import javax.swing.*;
import java.awt.*;

public class MainPanel extends JPanel {

    private final GeneratorPanel generatorPanel;
    private final FormPanel formPanel;
    private final RecordPanel recordPanel;

    public MainPanel() {

        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(1300, 700));

            JPanel topPanel = new JPanel();
                JLabel title = new JLabel("GESTOR DE CONTRASEÑAS");
                    title.setLayout(new FlowLayout(FlowLayout.CENTER));
                    title.setFont(new Font("Arial", Font.BOLD,26));
                    title.setForeground(new Color(102,0,51));
            topPanel.add(title);

        generatorPanel = new GeneratorPanel();
        formPanel = new FormPanel();
        recordPanel = new RecordPanel();

            JPanel mainPanel = new JPanel();
                mainPanel.setLayout(new BoxLayout(mainPanel,BoxLayout.Y_AXIS));
                JPanel genFormPanel = new JPanel(new GridLayout(1, 2, 10, 0));
                    genFormPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
                    genFormPanel.add(generatorPanel);
                    genFormPanel.add(formPanel);
                mainPanel.add(genFormPanel);
                mainPanel.add(recordPanel);

        add(topPanel,BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
    }


    public GeneratorPanel getGeneratorPanel() { return generatorPanel; }
    public FormPanel getFormPanel() { return formPanel; }
    public RecordPanel getRecordPanel() { return recordPanel; }
}
