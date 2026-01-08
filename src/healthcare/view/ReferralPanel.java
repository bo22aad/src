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

public class ReferralPanel extends JPanel {

    public ReferralPanel() {
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Referral Management", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JTextArea displayArea = new JTextArea();
        displayArea.setEditable(false);

        JButton createButton = new JButton("Create Referral");
        JButton updateButton = new JButton("Update Status");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(createButton);
        buttonPanel.add(updateButton);

        add(title, BorderLayout.NORTH);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}
