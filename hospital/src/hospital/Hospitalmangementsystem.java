package hospital;
import javax.swing.*;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Vector;
public class Hospitalmangementsystem extends JFrame {
    static final String URL = "jdbc:mysql://localhost:3306/Hospital";
    static final String USER = "root";
    static final String PASSWORD = "Sreedhar@123";
    static Connection conn;
    public Hospitalmangementsystem() {
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "DB Connection Failed!", "Error", JOptionPane.ERROR_MESSAGE);

            System.exit(1);

        }



        setTitle("Hospital Management System");

        setSize(800, 600);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());



        JLabel heading = new JLabel("Hospital Management System", JLabel.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 24));

        add(heading, BorderLayout.NORTH);



        JPanel btnPanel = new JPanel(new GridLayout(3, 3, 10, 10));



        String[] buttons = {

            "Add Patient", "View Patients", "Update Patient", "Delete Patient",

            "Add Doctor", "View Doctors", "Book Appointment", "View Appointments", "Exit"

        };



        for (String text : buttons) {

            JButton btn = new JButton(text);

            btn.addActionListener(e -> handleAction(text));

            btnPanel.add(btn);

        }



        add(btnPanel, BorderLayout.CENTER);

    }



    private void handleAction(String action) {

        switch (action) {

            case "Add Patient": addPatient(); break;

            case "View Patients": viewTable("SELECT * FROM Patients"); break;

            case "Update Patient": updatePatient(); break;

            case "Delete Patient": deletePatient(); break;

            case "Add Doctor": addDoctor(); break;

            case "View Doctors": viewTable("SELECT * FROM Doctors"); break;

            case "Book Appointment": bookAppointment(); break;

            case "View Appointments": viewTable("SELECT * FROM Appointments"); break;

            case "Exit": System.exit(0); break;

        }

    }



    private void addPatient() {

        JTextField name = new JTextField();

        JTextField age = new JTextField();

        JTextField disease = new JTextField();

        JTextField contact = new JTextField();

        JTextField date = new JTextField("YYYY-MM-DD");



        Object[] fields = {

            "Name:", name,

            "Age:", age,

            "Disease:", disease,

            "Contact:", contact,

            "Admission Date:", date

        };



        int option = JOptionPane.showConfirmDialog(this, fields, "Add Patient", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {

            try {

                PreparedStatement ps = conn.prepareStatement(

                    "INSERT INTO Patients (Name, Age, Disease, Contact, AdmissionDate) VALUES (?, ?, ?, ?, ?)");

                ps.setString(1, name.getText());

                ps.setInt(2, Integer.parseInt(age.getText()));

                ps.setString(3, disease.getText());

                ps.setString(4, contact.getText());

                ps.setDate(5, Date.valueOf(date.getText()));

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "✅ Patient Added Successfully!");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());

            }

        }

    }



    private void updatePatient() {

        JTextField id = new JTextField();

        JTextField disease = new JTextField();

        JTextField contact = new JTextField();



        Object[] fields = {

            "Patient ID:", id,

            "New Disease:", disease,

            "New Contact:", contact

        };



        int option = JOptionPane.showConfirmDialog(this, fields, "Update Patient", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {

            try {

                PreparedStatement ps = conn.prepareStatement(

                    "UPDATE Patients SET Contact = ?, Disease = ? WHERE PatientID = ?");

                ps.setString(1, contact.getText());

                ps.setString(2, disease.getText());

                ps.setInt(3, Integer.parseInt(id.getText()));

                int rows = ps.executeUpdate();

                JOptionPane.showMessageDialog(this, rows > 0 ? "✅ Updated!" : "⚠️ Patient not found.");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());

            }

        }

    }



    private void deletePatient() {

        String id = JOptionPane.showInputDialog(this, "Enter Patient ID to delete:");

        if (id != null && !id.isEmpty()) {

            try {

                PreparedStatement ps = conn.prepareStatement("DELETE FROM Patients WHERE PatientID = ?");

                ps.setInt(1, Integer.parseInt(id));

                int rows = ps.executeUpdate();

                JOptionPane.showMessageDialog(this, rows > 0 ? "✅ Deleted!" : "⚠️ Patient not found.");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());

            }

        }

    }



    private void addDoctor() {

        JTextField name = new JTextField();

        JTextField spec = new JTextField();

        JTextField avail = new JTextField();

        JTextField contact = new JTextField();



        Object[] fields = {

            "Name:", name,

            "Specialization:", spec,

            "Availability:", avail,

            "Contact:", contact

        };



        int option = JOptionPane.showConfirmDialog(this, fields, "Add Doctor", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {

            try {

                PreparedStatement ps = conn.prepareStatement(

                    "INSERT INTO Doctors (Name, Specialization, Availability, Contact) VALUES (?, ?, ?, ?)");

                ps.setString(1, name.getText());

                ps.setString(2, spec.getText());

                ps.setString(3, avail.getText());

                ps.setString(4, contact.getText());

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "✅ Doctor Added!");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());

            }

        }

    }



    private void bookAppointment() {

        JTextField pid = new JTextField();

        JTextField did = new JTextField();

        JTextField date = new JTextField("YYYY-MM-DD");

        JTextField time = new JTextField("HH:MM:SS");

        JTextField status = new JTextField();



        Object[] fields = {

            "Patient ID:", pid,

            "Doctor ID:", did,

            "Date:", date,

            "Time:", time,

            "Status:", status

        };



        int option = JOptionPane.showConfirmDialog(this, fields, "Book Appointment", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {

            try {

                PreparedStatement ps = conn.prepareStatement(

                    "INSERT INTO Appointments (PatientID, DoctorID, Date, Time, Status) VALUES (?, ?, ?, ?, ?)");

                ps.setInt(1, Integer.parseInt(pid.getText()));

                ps.setInt(2, Integer.parseInt(did.getText()));

                ps.setDate(3, Date.valueOf(date.getText()));

                ps.setTime(4, Time.valueOf(time.getText()));

                ps.setString(5, status.getText());

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "✅ Appointment Booked!");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());

            }

        }

    }



    private void viewTable(String query) {

        try {

            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery(query);

            ResultSetMetaData rsmd = rs.getMetaData();



            Vector<String> cols = new Vector<>();

            for (int i = 1; i <= rsmd.getColumnCount(); i++) {

                cols.add(rsmd.getColumnName(i));

            }



            Vector<Vector<Object>> data = new Vector<>();

            while (rs.next()) {

                Vector<Object> row = new Vector<>();

                for (int i = 1; i <= rsmd.getColumnCount(); i++) {

                    row.add(rs.getObject(i));

                }

                data.add(row);

            }



            // Create table and model

            JTable table = new JTable(data, cols);

            TableRowSorter<TableModel> sorter = new TableRowSorter<>(table.getModel());

            table.setRowSorter(sorter);



            // Search field

            JTextField searchField = new JTextField(20);

            JLabel searchLabel = new JLabel("Search: ");

            JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

            searchPanel.add(searchLabel);

            searchPanel.add(searchField);



            // Search filter logic

            searchField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {

                public void insertUpdate(javax.swing.event.DocumentEvent e) {

                    filter();

                }



                public void removeUpdate(javax.swing.event.DocumentEvent e) {

                    filter();

                }



                public void changedUpdate(javax.swing.event.DocumentEvent e) {

                    filter();

                }



                private void filter() {

                    String text = searchField.getText();

                    if (text.trim().length() == 0) {

                        sorter.setRowFilter(null);

                    } else {

                        sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));

                    }

                }

            });



            // Scroll pane for table

            JScrollPane scrollPane = new JScrollPane(table);

            scrollPane.setPreferredSize(new Dimension(750, 400));



            // Dialog to show everything

            JDialog dialog = new JDialog(this, "Records", true);

            dialog.setLayout(new BorderLayout());

            dialog.add(searchPanel, BorderLayout.NORTH);

            dialog.add(scrollPane, BorderLayout.CENTER);



            dialog.pack();

            dialog.setLocationRelativeTo(this);

            dialog.setVisible(true);



        } catch (SQLException e) {

            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());

        }

    }



    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new Hospitalmangementsystem().setVisible(true);

        });

    }

}

