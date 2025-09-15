
package com.hms.shared;

import javax.swing.*;

public class Dashboard extends JFrame {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTabbedPane tabs;

    public Dashboard() {
        setTitle("Hospital Management System - Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        tabs = new JTabbedPane();

        // 👇 These will load modules when teammates create them
        tabs.add("Staff", new JPanel());     
        tabs.add("Doctor", new JPanel());
        tabs.add("Patient", new JPanel());
        tabs.add("Pharmacy", new JPanel());

        add(tabs);
    }
}

