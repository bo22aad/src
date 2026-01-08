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

public class PatientPanel extends JPanel {

    public PatientPanel() {
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Patient Management", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JTextArea displayArea = new JTextArea();
        displayArea.setEditable(false);

        JButton addButton = new JButton("Add Patient");
        JButton deleteButton = new JButton("Delete Patient");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);

        add(title, BorderLayout.NORTH);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}