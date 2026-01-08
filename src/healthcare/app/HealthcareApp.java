
package healthcare.app;

import healthcare.view.MainFrame;

import javax.swing.SwingUtilities;

/*
 * Author: Benoydas Omanadas
 * Main entry point for the Healthcare Management System
 */

public class HealthcareApp {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame();
            mainFrame.setVisible(true);
        });
    }
}
