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

public class FacilityPanel extends JPanel {

    public FacilityPanel() {
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Facilities Overview", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JTextArea displayArea = new JTextArea();
        displayArea.setEditable(false);

        JButton loadButton = new JButton("Load Facilities");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(loadButton);

        add(title, BorderLayout.NORTH);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}
