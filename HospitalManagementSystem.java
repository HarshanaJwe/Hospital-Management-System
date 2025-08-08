import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Patient {
    String id;
    String name;
    int age;
    String gender;
    String contact;
    String address;
    String bloodGroup;
    String disease;
    String admissionDate;
    String ward;

    public Patient(String id, String name, int age, String gender, String contact, String address,
                   String bloodGroup, String disease, String admissionDate, String ward) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.contact = contact;
        this.address = address;
        this.bloodGroup = bloodGroup;
        this.disease = disease;
        this.admissionDate = admissionDate;
        this.ward = ward;
    }

    @Override
    public String toString() {
        return "ID: " + id +
               " | Name: " + name +
               " | Age: " + age +
               " | Gender: " + gender +
               " | Contact: " + contact +
               " | Address: " + address +
               " | Blood Group: " + bloodGroup +
               " | Disease: " + disease +
               " | Admission Date: " + admissionDate +
               " | Ward: " + ward;
    }
}

public class HospitalManagementSystem extends JFrame implements ActionListener {
    JButton addPatientBtn, viewPatientsBtn, exitBtn;
    ArrayList<Patient> patients = new ArrayList<>();

    public HospitalManagementSystem() {
        setTitle("Hospital Management System");
        setSize(450, 300);
        setLayout(new GridLayout(3, 1, 10, 10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        addPatientBtn = new JButton("Register New Patient");
        viewPatientsBtn = new JButton("View Patient Records");
        exitBtn = new JButton("Exit");

        add(addPatientBtn);
        add(viewPatientsBtn);
        add(exitBtn);

        addPatientBtn.addActionListener(this);
        viewPatientsBtn.addActionListener(this);
        exitBtn.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addPatientBtn) {
            registerPatient();
        } else if (e.getSource() == viewPatientsBtn) {
            viewPatients();
        } else if (e.getSource() == exitBtn) {
            System.exit(0);
        }
    }

    private void registerPatient() {
        try {
            String id = getInput("Enter Patient ID:");
            String name = getInput("Enter Full Name:");
            int age = Integer.parseInt(getInput("Enter Age:"));
            String gender = getInput("Enter Gender (M/F):");
            String contact = getInput("Enter Contact Number:");
            String address = getInput("Enter Address:");
            String bloodGroup = getInput("Enter Blood Group:");
            String disease = getInput("Enter Disease:");
            String admissionDate = getInput("Enter Admission Date (YYYY-MM-DD):");
            String ward = getInput("Enter Ward (A/B/C/...):");

            Patient patient = new Patient(id, name, age, gender, contact, address,
                                          bloodGroup, disease, admissionDate, ward);
            patients.add(patient);
            JOptionPane.showMessageDialog(this, "✅ Patient registered successfully!");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "❌ Invalid input for age.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "❌ Registration canceled or failed.");
        }
    }

    private String getInput(String message) {
        String input = JOptionPane.showInputDialog(this, message);
        if (input == null || input.trim().isEmpty()) {
            throw new RuntimeException("Input canceled or empty");
        }
        return input.trim();
    }

    private void viewPatients() {
        if (patients.isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ No patient records found.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < patients.size(); i++) {
            sb.append((i + 1)).append(". ").append(patients.get(i)).append("\n\n");
        }

        JTextArea textArea = new JTextArea(sb.toString());
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(600, 300));

        JOptionPane.showMessageDialog(this, scrollPane, "📋 Patient Records", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(HospitalManagementSystem::new);
    }
}
