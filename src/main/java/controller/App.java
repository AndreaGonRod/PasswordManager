package controller;
import gui.MainFrame;
import javax.swing.*;
import java.sql.SQLException;

public class App {

    public static void main(String[] args) throws SQLException{

        try {
            UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
        } catch (UnsupportedLookAndFeelException e) {
            throw new RuntimeException(e);
        }

        SwingUtilities.invokeLater(MainFrame::new);

    }
}


