import hospital.Appointment;
import hospital.Doctor;
import hospital.HospitalManager;
import hospital.Patient;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class HospitalGUI extends JFrame {
    private HospitalManager manager;
    private JTabbedPane tabbedPane;

    public HospitalGUI() {
        manager = new HospitalManager();
        setTitle("Hospital Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Patients", createPatientPanel());
        tabbedPane.addTab("Doctors", createDoctorPanel());
        tabbedPane.addTab("Appointments", createAppointmentPanel());

        add(tabbedPane);
    }

    private JPanel createPatientPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel inputPanel = new JPanel(new GridLayout(6, 2));

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField ageField = new JTextField();
        JTextField genderField = new JTextField();
        JTextField ailmentField = new JTextField();
        JButton addButton = new JButton("Add Patient");

        inputPanel.add(new JLabel("ID:"));
        inputPanel.add(idField);
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Age:"));
        inputPanel.add(ageField);
        inputPanel.add(new JLabel("Gender:"));
        inputPanel.add(genderField);
        inputPanel.add(new JLabel("Ailment:"));
        inputPanel.add(ailmentField);
        inputPanel.add(new JLabel(""));
        inputPanel.add(addButton);

        String[] columns = { "ID", "Name", "Age", "Gender", "Ailment" };
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        addButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                String gender = genderField.getText();
                String ailment = ailmentField.getText();

                Patient newPatient = new Patient(id, name, age, gender, ailment);
                manager.addPatient(newPatient); // This prints to console, we might want to capture output or modify
                                                // manager to return boolean/throw exception
                refreshPatientTable(model);

                // Clear fields
                idField.setText("");
                nameField.setText("");
                ageField.setText("");
                genderField.setText("");
                ailmentField.setText("");

                JOptionPane.showMessageDialog(this, "Patient added successfully!");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid input! Please enter valid numbers for ID and Age.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error adding patient: " + ex.getMessage(), "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    private void refreshPatientTable(DefaultTableModel model) {
        model.setRowCount(0);
        for (Patient p : manager.getPatients()) {
            model.addRow(new Object[] { p.getId(), p.getName(), p.getAge(), p.getGender(), p.getAilment() });
        }
    }

    private JPanel createDoctorPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel inputPanel = new JPanel(new GridLayout(4, 2));

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField specField = new JTextField();
        JButton addButton = new JButton("Add Doctor");

        inputPanel.add(new JLabel("ID:"));
        inputPanel.add(idField);
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Specialization:"));
        inputPanel.add(specField);
        inputPanel.add(new JLabel(""));
        inputPanel.add(addButton);

        String[] columns = { "ID", "Name", "Specialization" };
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        addButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                String spec = specField.getText();

                Doctor newDoctor = new Doctor(id, name, spec);
                manager.addDoctor(newDoctor);
                refreshDoctorTable(model);

                idField.setText("");
                nameField.setText("");
                specField.setText("");

                JOptionPane.showMessageDialog(this, "Doctor added successfully!");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID! Please enter a number.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    private void refreshDoctorTable(DefaultTableModel model) {
        model.setRowCount(0);
        for (Doctor d : manager.getDoctors()) {
            model.addRow(new Object[] { d.getId(), d.getName(), d.getSpecialization() });
        }
    }

    private JPanel createAppointmentPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel inputPanel = new JPanel(new GridLayout(4, 2));

        JTextField pIdField = new JTextField();
        JTextField dIdField = new JTextField();
        JTextField dateField = new JTextField();
        JButton addButton = new JButton("Schedule Appointment");

        inputPanel.add(new JLabel("Patient ID:"));
        inputPanel.add(pIdField);
        inputPanel.add(new JLabel("Doctor ID:"));
        inputPanel.add(dIdField);
        inputPanel.add(new JLabel("Date (YYYY-MM-DD):"));
        inputPanel.add(dateField);
        inputPanel.add(new JLabel(""));
        inputPanel.add(addButton);

        String[] columns = { "ID", "Patient ID", "Doctor ID", "Date" };
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        addButton.addActionListener(e -> {
            try {
                int pId = Integer.parseInt(pIdField.getText());
                int dId = Integer.parseInt(dIdField.getText());
                String date = dateField.getText();

                manager.scheduleAppointment(pId, dId, date);
                refreshAppointmentTable(model);

                pIdField.setText("");
                dIdField.setText("");
                dateField.setText("");

                JOptionPane.showMessageDialog(this, "Appointment scheduled (check console for errors if not listed)!");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID! Please enter numbers.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    private void refreshAppointmentTable(DefaultTableModel model) {
        model.setRowCount(0);
        for (Appointment a : manager.getAppointments()) {
            model.addRow(new Object[] { a.getId(), a.getPatientId(), a.getDoctorId(), a.getDate() });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new HospitalGUI().setVisible(true);
        });
    }
}
