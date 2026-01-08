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

public class AppointmentPanel extends JPanel {

    public AppointmentPanel() {
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Appointment Scheduling", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JTextArea displayArea = new JTextArea();
        displayArea.setEditable(false);

        JButton scheduleButton = new JButton("Schedule Appointment");
        JButton cancelButton = new JButton("Cancel Appointment");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(scheduleButton);
        buttonPanel.add(cancelButton);

        add(title, BorderLayout.NORTH);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}
