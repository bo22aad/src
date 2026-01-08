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

public class MainFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel contentPanel;

    public MainFrame() {
        setTitle("Healthcare Management System");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        contentPanel.add(new PatientPanel(), "PATIENTS");
        contentPanel.add(new AppointmentPanel(), "APPOINTMENTS");
        contentPanel.add(new PrescriptionPanel(), "PRESCRIPTIONS");
        contentPanel.add(new ReferralPanel(), "REFERRALS");
        contentPanel.add(new ClinicianPanel(), "CLINICIANS");
        contentPanel.add(new FacilityPanel(), "FACILITIES");

        add(createSidebar(), BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel(new GridLayout(6, 1, 5, 5));
        sidebar.setPreferredSize(new Dimension(200, 0));

        sidebar.add(createNavButton("Patients", "PATIENTS"));
        sidebar.add(createNavButton("Appointments", "APPOINTMENTS"));
        sidebar.add(createNavButton("Prescriptions", "PRESCRIPTIONS"));
        sidebar.add(createNavButton("Referrals", "REFERRALS"));
        sidebar.add(createNavButton("Clinicians", "CLINICIANS"));
        sidebar.add(createNavButton("Facilities", "FACILITIES"));

        return sidebar;
    }

    private JButton createNavButton(String text, String card) {
        JButton button = new JButton(text);
        button.addActionListener(e -> cardLayout.show(contentPanel, card));
        return button;
    }
}
