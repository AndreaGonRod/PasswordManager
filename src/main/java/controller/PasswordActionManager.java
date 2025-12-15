package controller;
import database.Database;
import gui.FormPanel;
import gui.GeneratorPanel;
import gui.MainPanel;
import gui.UIStyles;
import model.Password;
import model.PasswordManager;
import model.PasswordRecord;
import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class PasswordActionManager implements ActionListener {

    private MainPanel mainPanel;
    private char[] generatedPassword;
    private final ArrayList<PasswordRecord> recordsList;

    public PasswordActionManager(MainPanel mainPanel, ArrayList<PasswordRecord> recordsList){
        this.mainPanel = mainPanel;
        this.recordsList = recordsList;
    }

        @Override
        public void actionPerformed(ActionEvent e) {
            GeneratorPanel generator = mainPanel.getGeneratorPanel();
            if (e.getSource() == generator.getGenerateButton()) {
                Password password = new Password();
                int length = Integer.parseInt(generator.getLengthField().getText());
                password.generatePassword(length);
                generatedPassword = password.getGeneratedPassword();

                if(generator.getShowButton().getText().equals("MOSTRAR")) {
                    generator.getPasswordField().setText("*".repeat(generatedPassword.length));
                }else generator.getPasswordField().setText(new String(generatedPassword));
            }
            if (e.getSource() == generator.getShowButton()) {
                if (generatedPassword == null) return;

                if (generator.getShowButton().getText().equals("MOSTRAR")) {
                    generator.getPasswordField().setText(new String(generatedPassword));
                    generator.getShowButton().setText("OCULTAR");

                } else {
                    generator.getPasswordField().setText("*".repeat(generatedPassword.length));
                    generator.getShowButton().setText("MOSTRAR");
                }
            }
            if(e.getSource() == generator.getCopyButton()){
                if(generatedPassword == null) return;

                Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(new String(generatedPassword)), null);
                generator.getCopyButton().setFont(new Font("Arial", Font.ITALIC,16));
                generator.getCopyButton().setText("¡Copiado!");
                generator.getCopyButton().setBackground(new Color(137,137,137));
                Timer timer = new Timer(2500, ev -> {
                    generator.getCopyButton().setFont(new Font("Arial", Font.BOLD,16));
                    generator.getCopyButton().setText("COPIAR");
                    generator.getCopyButton().setBackground(new Color(102,0,51));
                });
                timer.setRepeats(false);
                timer.start();
            }
            FormPanel form = mainPanel.getFormPanel();
            if(e.getSource() == form.getSaveButton()){
                UIStyles ui = new UIStyles();

                if(generatedPassword == null) return;
                if(form.getPlatformField().getText().isBlank()){
                    form.getPlatformField().setBorder(BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(ui.burgundyColor,2,true),
                            BorderFactory.createEmptyBorder(0,5,0,0)
                    ));
                    form.getPlatformField().requestFocusInWindow();
                    form.getPlatformField().repaint();
                    return;
                }

                if(form.getEmailField().getText().isBlank()){
                    form.getEmailField().setBorder(BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(new Color(152,0,101),2,true),
                            BorderFactory.createEmptyBorder(0,5,0,0)
                    ));
                    form.getEmailField().requestFocusInWindow();
                    form.getEmailField().repaint();
                    return;
                }

                Database db = new Database();
                try (Connection conn = db.setConnection()) {
                    form.getPlatformField().setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY,1,true), BorderFactory.createEmptyBorder(0,5,0,0)));
                    form.getEmailField().setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY,1,true), BorderFactory.createEmptyBorder(0,5,0,0)));
                    PasswordRecord record = new PasswordRecord(form.getPlatformField().getText(),form.getEmailField().getText(),form.getUsernameField().getText(),new String(generatedPassword));
                    recordsList.add(record);
                    PasswordManager passwordManager = new PasswordManager();
                    passwordManager.insertPassword(record);
                    String formattedDate = record.getCreatedAt().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
                    mainPanel.getRecordPanel().addRecord(
                            formattedDate,
                            record.getPlatform(),
                            record.getEmail(),
                            record.getUsername(),
                            record.getPassword());

                    form.getSaveButton().setFont(new Font("Arial", Font.ITALIC,16));
                    form.getSaveButton().setText("¡Guardado!");
                    form.getSaveButton().setBackground(new Color(137,137,137));
                    Timer timer = new Timer(2500, ev -> {
                        form.getSaveButton().setFont(new Font("Arial", Font.BOLD,16));
                        form.getSaveButton().setText("GUARDAR");
                        form.getSaveButton().setBackground(new Color(102,0,51));
                    });
                    timer.setRepeats(false);
                    timer.start();


                } catch (SQLException exception) {
                    exception.printStackTrace();
                }
            }

        }
    }

