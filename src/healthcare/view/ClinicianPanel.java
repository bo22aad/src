/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.view;

import javax.swing.*;
import java.awt.*;

/*
 * Author: Benoydas Omanadas
 */

public class ClinicianPanel extends JPanel {

    public ClinicianPanel() {
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Clinician Directory", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JTextArea displayArea = new JTextArea();
        displayArea.setEditable(false);

        JButton viewButton = new JButton("View Clinicians");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(viewButton);

        add(title, BorderLayout.NORTH);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}
