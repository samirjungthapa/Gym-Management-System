import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

/**
 * Main GUI application for the Gym Management System.
 * Provides a Swing-based interface to manage Regular and Premium gym members,
 * track attendance, process payments, and persist member data to file.
 *
 * @author Samir Jung Thapa
 * @version 1.0
 */
public class GymGUI extends JFrame {
    private ArrayList<GymMember> members = new ArrayList<>();
    
    private JTextField idField, nameField, locationField, phoneField, emailField, 
                      referralField, removalReasonField, trainerField, paidAmountField;
    private JRadioButton maleButton, femaleButton;
    private ButtonGroup genderGroup;
    private JComboBox<String> dobYearCombo, dobMonthCombo, dobDayCombo;
    private JComboBox<String> msYearCombo, msMonthCombo, msDayCombo;
    private JComboBox<String> planCombo;
    private JTextField regularPriceField, premiumChargeField, discountField;
    private JTextArea displayArea;

    public GymGUI() {
        setTitle("Gym Management System");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(240, 240, 240));

        JLabel titleLabel = new JLabel("Gym Member Management", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBackground(Color.WHITE);
        inputPanel.setBorder(BorderFactory.createTitledBorder("Member Details"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        inputPanel.add(new JLabel("Member ID:"), gbc);
        gbc.gridx = 1;
        idField = new JTextField(15);
        inputPanel.add(idField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        inputPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        nameField = new JTextField(15);
        inputPanel.add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        inputPanel.add(new JLabel("Location:"), gbc);
        gbc.gridx = 1;
        locationField = new JTextField(15);
        inputPanel.add(locationField, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        inputPanel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        phoneField = new JTextField(15);
        inputPanel.add(phoneField, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        inputPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        emailField = new JTextField(15);
        inputPanel.add(emailField, gbc);

        gbc.gridx = 0; gbc.gridy = 5;
        inputPanel.add(new JLabel("Gender:"), gbc);
        gbc.gridx = 1;
        maleButton = new JRadioButton("Male");
        femaleButton = new JRadioButton("Female");
        genderGroup = new ButtonGroup();
        genderGroup.add(maleButton);
        genderGroup.add(femaleButton);
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderPanel.setBackground(Color.WHITE);
        genderPanel.add(maleButton);
        genderPanel.add(femaleButton);
        inputPanel.add(genderPanel, gbc);

        gbc.gridx = 0; gbc.gridy = 6;
        inputPanel.add(new JLabel("DOB (YYYY-MM-DD):"), gbc);
        gbc.gridx = 1;
        dobYearCombo = new JComboBox<>(generateYears(1980, 2010));
        dobMonthCombo = new JComboBox<>(new String[]{"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"});
        dobDayCombo = new JComboBox<>(generateDays());
        JPanel dobPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        dobPanel.setBackground(Color.WHITE);
        dobPanel.add(dobYearCombo);
        dobPanel.add(new JLabel("-"));
        dobPanel.add(dobMonthCombo);
        dobPanel.add(new JLabel("-"));
        dobPanel.add(dobDayCombo);
        inputPanel.add(dobPanel, gbc);

        gbc.gridx = 0; gbc.gridy = 7;
        inputPanel.add(new JLabel("Start Date (YYYY-MM-DD):"), gbc);
        gbc.gridx = 1;
        msYearCombo = new JComboBox<>(new String[]{"2024", "2025", "2026"});
        msMonthCombo = new JComboBox<>(new String[]{"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"});
        msDayCombo = new JComboBox<>(generateDays());
        JPanel msPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        msPanel.setBackground(Color.WHITE);
        msPanel.add(msYearCombo);
        msPanel.add(new JLabel("-"));
        msPanel.add(msMonthCombo);
        msPanel.add(new JLabel("-"));
        msPanel.add(msDayCombo);
        inputPanel.add(msPanel, gbc);

        gbc.gridx = 0; gbc.gridy = 8;
        inputPanel.add(new JLabel("Referral Source:"), gbc);
        gbc.gridx = 1;
        referralField = new JTextField(15);
        inputPanel.add(referralField, gbc);

        gbc.gridx = 0; gbc.gridy = 9;
        inputPanel.add(new JLabel("Paid Amount:"), gbc);
        gbc.gridx = 1;
        paidAmountField = new JTextField(15);
        inputPanel.add(paidAmountField, gbc);

        gbc.gridx = 0; gbc.gridy = 10;
        inputPanel.add(new JLabel("Removal Reason:"), gbc);
        gbc.gridx = 1;
        removalReasonField = new JTextField(15);
        inputPanel.add(removalReasonField, gbc);

        gbc.gridx = 0; gbc.gridy = 11;
        inputPanel.add(new JLabel("Trainer's Name:"), gbc);
        gbc.gridx = 1;
        trainerField = new JTextField(15);
        inputPanel.add(trainerField, gbc);

        gbc.gridx = 0; gbc.gridy = 12;
        inputPanel.add(new JLabel("Plan (Regular Only):"), gbc);
        gbc.gridx = 1;
        planCombo = new JComboBox<>(new String[]{"basic", "standard", "deluxe"});
        inputPanel.add(planCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 13;
        inputPanel.add(new JLabel("Regular Plan Price:"), gbc);
        gbc.gridx = 1;
        regularPriceField = new JTextField(15);
        regularPriceField.setEditable(false);
        inputPanel.add(regularPriceField, gbc);

        gbc.gridx = 0; gbc.gridy = 14;
        inputPanel.add(new JLabel("Premium Plan Charge:"), gbc);
        gbc.gridx = 1;
        premiumChargeField = new JTextField("50000.0", 15);
        premiumChargeField.setEditable(false);
        inputPanel.add(premiumChargeField, gbc);

        gbc.gridx = 0; gbc.gridy = 15;
        inputPanel.add(new JLabel("Discount Amount:"), gbc);
        gbc.gridx = 1;
        discountField = new JTextField(15);
        discountField.setEditable(false);
        inputPanel.add(discountField, gbc);

        JPanel buttonPanel = new JPanel(new GridLayout(2, 7, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        buttonPanel.setBackground(new Color(240, 240, 240));
        JButton addRegularButton = new JButton("Add Regular");
        JButton addPremiumButton = new JButton("Add Premium");
        JButton activateButton = new JButton("Activate");
        JButton deactivateButton = new JButton("Deactivate");
        JButton markAttendanceButton = new JButton("Mark Attendance");
        JButton upgradePlanButton = new JButton("Upgrade Plan");
        JButton calcDiscountButton = new JButton("Calc Discount");
        JButton revertRegularButton = new JButton("Revert Regular");
        JButton revertPremiumButton = new JButton("Revert Premium");
        JButton payDueButton = new JButton("Pay Due");
        JButton displayButton = new JButton("Display");
        JButton clearButton = new JButton("Clear");
        JButton saveButton = new JButton("Save to File");
        JButton readButton = new JButton("Read from File");

        Font buttonFont = new Font("Arial", Font.PLAIN, 14);
        Color buttonColor = new Color(0, 120, 215);
        for (JButton btn : new JButton[]{addRegularButton, addPremiumButton, activateButton, 
                                        deactivateButton, markAttendanceButton, upgradePlanButton, 
                                        calcDiscountButton, revertRegularButton, revertPremiumButton, 
                                        payDueButton, displayButton, clearButton, saveButton, readButton}) {
            btn.setFont(buttonFont);
            btn.setBackground(buttonColor);
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
        }

        buttonPanel.add(addRegularButton);
        buttonPanel.add(addPremiumButton);
        buttonPanel.add(activateButton);
        buttonPanel.add(deactivateButton);
        buttonPanel.add(markAttendanceButton);
        buttonPanel.add(upgradePlanButton);
        buttonPanel.add(calcDiscountButton);
        buttonPanel.add(revertRegularButton);
        buttonPanel.add(revertPremiumButton);
        buttonPanel.add(payDueButton);
        buttonPanel.add(displayButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(readButton);

        displayArea = new JTextArea(10, 40);
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Member Information"));

        add(inputPanel, BorderLayout.WEST);
        add(buttonPanel, BorderLayout.SOUTH);
        add(scrollPane, BorderLayout.CENTER);

        addRegularButton.addActionListener(e -> addRegularMember());
        addPremiumButton.addActionListener(e -> addPremiumMember());
        activateButton.addActionListener(e -> activateMembership());
        deactivateButton.addActionListener(e -> deactivateMembership());
        markAttendanceButton.addActionListener(e -> markAttendance());
        upgradePlanButton.addActionListener(e -> upgradePlan());
        calcDiscountButton.addActionListener(e -> calculateDiscount());
        revertRegularButton.addActionListener(e -> revertRegularMember());
        revertPremiumButton.addActionListener(e -> revertPremiumMember());
        payDueButton.addActionListener(e -> payDueAmount());
        displayButton.addActionListener(e -> displayMembers());
        clearButton.addActionListener(e -> clearFields());
        saveButton.addActionListener(e -> saveToFile());
        readButton.addActionListener(e -> readFromFile());
    }

    private String[] generateYears(int start, int end) {
        String[] years = new String[end - start + 1];
        for (int i = 0; i < years.length; i++) {
            years[i] = String.valueOf(start + i);
        }
        return years;
    }

    private String[] generateDays() {
        String[] days = new String[31];
        for (int i = 0; i < days.length; i++) {
            days[i] = String.format("%02d", i + 1);
        }
        return days;
    }

    private void addRegularMember() {
        try {
            int id = Integer.parseInt(idField.getText());
            if (isIdDuplicate(id)) {
                JOptionPane.showMessageDialog(this, "ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String name = nameField.getText().trim();
            String location = locationField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();
            String gender = maleButton.isSelected() ? "Male" : femaleButton.isSelected() ? "Female" : "";
            String dob = dobYearCombo.getSelectedItem() + "-" + dobMonthCombo.getSelectedItem() + "-" + dobDayCombo.getSelectedItem();
            String startDate = msYearCombo.getSelectedItem() + "-" + msMonthCombo.getSelectedItem() + "-" + msDayCombo.getSelectedItem();
            String referral = referralField.getText().trim();

            if (name.isEmpty() || location.isEmpty() || phone.isEmpty() || email.isEmpty() || gender.isEmpty() || referral.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all required fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            RegularMember member = new RegularMember(id, name, location, phone, email, gender, dob, startDate, referral);
            members.add(member);
            regularPriceField.setText("6500.0");
            JOptionPane.showMessageDialog(this, "Regular Member Added!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addPremiumMember() {
        try {
            int id = Integer.parseInt(idField.getText());
            if (isIdDuplicate(id)) {
                JOptionPane.showMessageDialog(this, "ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String name = nameField.getText().trim();
            String location = locationField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();
            String gender = maleButton.isSelected() ? "Male" : femaleButton.isSelected() ? "Female" : "";
            String dob = dobYearCombo.getSelectedItem() + "-" + dobMonthCombo.getSelectedItem() + "-" + dobDayCombo.getSelectedItem();
            String startDate = msYearCombo.getSelectedItem() + "-" + msMonthCombo.getSelectedItem() + "-" + msDayCombo.getSelectedItem();
            String trainer = trainerField.getText().trim();

            if (name.isEmpty() || location.isEmpty() || phone.isEmpty() || email.isEmpty() || gender.isEmpty() || trainer.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all required fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            PremiumMember member = new PremiumMember(id, name, location, phone, email, gender, dob, startDate, trainer);
            members.add(member);
            premiumChargeField.setText("50000.0");
            JOptionPane.showMessageDialog(this, "Premium Member Added!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean isIdDuplicate(int id) {
        for (GymMember member : members) {
            if (member.getId() == id) {
                return true;
            }
        }
        return false;
    }

    private void activateMembership() {
        try {
            int id = Integer.parseInt(idField.getText());
            GymMember member = findMember(id);
            if (member != null) {
                member.activateMembership();
                JOptionPane.showMessageDialog(this, "Membership Activated!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Member not found!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deactivateMembership() {
        try {
            int id = Integer.parseInt(idField.getText());
            GymMember member = findMember(id);
            if (member != null) {
                member.deactivateMembership();
                JOptionPane.showMessageDialog(this, "Membership Deactivated!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Member not found!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void markAttendance() {
        try {
            int id = Integer.parseInt(idField.getText());
            GymMember member = findMember(id);
            if (member != null && member.isActiveStatus()) {
                member.markAttendance();
                JOptionPane.showMessageDialog(this, "Attendance Marked!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Member not found or not active!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void upgradePlan() {
        try {
            int id = Integer.parseInt(idField.getText());
            GymMember member = findMember(id);
            if (member instanceof RegularMember && member.isActiveStatus()) {
                RegularMember regular = (RegularMember) member;
                String newPlan = planCombo.getSelectedItem().toString();
                String message = regular.upgradePlan(newPlan);
                regularPriceField.setText(String.valueOf(regular.getPrice()));
                JOptionPane.showMessageDialog(this, message, "Result", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Invalid member or not active!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void calculateDiscount() {
        try {
            int id = Integer.parseInt(idField.getText());
            GymMember member = findMember(id);
            if (member instanceof PremiumMember) {
                PremiumMember premium = (PremiumMember) member;
                String message = premium.calculateDiscount();
                discountField.setText(String.valueOf(premium.getDiscountAmount()));
                JOptionPane.showMessageDialog(this, message, "Result", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Not a Premium Member!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void revertRegularMember() {
        try {
            int id = Integer.parseInt(idField.getText());
            GymMember member = findMember(id);
            if (member instanceof RegularMember) {
                ((RegularMember) member).revertRegularMember(removalReasonField.getText());
                JOptionPane.showMessageDialog(this, "Regular Member Reverted!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Not a Regular Member!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void revertPremiumMember() {
        try {
            int id = Integer.parseInt(idField.getText());
            GymMember member = findMember(id);
            if (member instanceof PremiumMember) {
                ((PremiumMember) member).revertPremiumMember();
                JOptionPane.showMessageDialog(this, "Premium Member Reverted!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Not a Premium Member!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void payDueAmount() {
        try {
            int id = Integer.parseInt(idField.getText());
            double amount = Double.parseDouble(paidAmountField.getText());
            GymMember member = findMember(id);
            if (member instanceof PremiumMember) {
                PremiumMember premium = (PremiumMember) member;
                String message = premium.payDueAmount(amount);
                JOptionPane.showMessageDialog(this, message, "Result", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Not a Premium Member!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID or amount!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void displayMembers() {
        displayArea.setText("");
        for (GymMember member : members) {
            if (member instanceof RegularMember) {
                RegularMember regular = (RegularMember) member;
                displayArea.append("Regular Member:\n");
                displayArea.append("ID: " + regular.getId() + "\n");
                displayArea.append("Name: " + regular.getName() + "\n");
                displayArea.append("Location: " + regular.getLocation() + "\n");
                displayArea.append("Phone: " + regular.getPhone() + "\n");
                displayArea.append("Email: " + regular.getEmail() + "\n");
                displayArea.append("Gender: " + regular.getGender() + "\n");
                displayArea.append("DOB: " + regular.getDOB() + "\n");
                displayArea.append("Start Date: " + regular.getMembershipStartDate() + "\n");
                displayArea.append("Referral: " + regular.getReferralSource() + "\n");
                displayArea.append("Plan: " + regular.getPlan() + "\n");
                displayArea.append("Price: " + regular.getPrice() + "\n");
                displayArea.append("Attendance: " + regular.getAttendance() + "\n");
                displayArea.append("Loyalty Points: " + regular.getLoyaltyPoints() + "\n");
                displayArea.append("Active: " + regular.isActiveStatus() + "\n");
                if (!regular.getRemovalReason().isEmpty()) {
                    displayArea.append("Removal Reason: " + regular.getRemovalReason() + "\n");
                }
                displayArea.append("\n");
            } else {
                PremiumMember premium = (PremiumMember) member;
                displayArea.append("Premium Member:\n");
                displayArea.append("ID: " + premium.getId() + "\n");
                displayArea.append("Name: " + premium.getName() + "\n");
                displayArea.append("Location: " + premium.getLocation() + "\n");
                displayArea.append("Phone: " + premium.getPhone() + "\n");
                displayArea.append("Email: " + premium.getEmail() + "\n");
                displayArea.append("Gender: " + premium.getGender() + "\n");
                displayArea.append("DOB: " + premium.getDOB() + "\n");
                displayArea.append("Start Date: " + premium.getMembershipStartDate() + "\n");
                displayArea.append("Trainer: " + premium.getPersonalTrainer() + "\n");
                displayArea.append("Paid Amount: " + premium.getPaidAmount() + "\n");
                displayArea.append("Full Payment: " + premium.isFullPayment() + "\n");
                displayArea.append("Remaining: " + (premium.getPremiumCharge() - premium.getPaidAmount()) + "\n");
                displayArea.append("Attendance: " + premium.getAttendance() + "\n");
                displayArea.append("Loyalty Points: " + premium.getLoyaltyPoints() + "\n");
                displayArea.append("Active: " + premium.isActiveStatus() + "\n");
                if (premium.isFullPayment()) {
                    displayArea.append("Discount: " + premium.getDiscountAmount() + "\n");
                }
                displayArea.append("\n");
            }
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        locationField.setText("");
        phoneField.setText("");
        emailField.setText("");
        referralField.setText("");
        removalReasonField.setText("");
        trainerField.setText("");
        paidAmountField.setText("");
        genderGroup.clearSelection();
        regularPriceField.setText("");
        discountField.setText("");
        dobYearCombo.setSelectedIndex(0);
        dobMonthCombo.setSelectedIndex(0);
        dobDayCombo.setSelectedIndex(0);
        msYearCombo.setSelectedIndex(0);
        msMonthCombo.setSelectedIndex(0);
        msDayCombo.setSelectedIndex(0);
        planCombo.setSelectedIndex(0);
    }

    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("MemberDetails.txt"))) {
            writer.write(String.format("%-5s %-15s %-15s %-15s %-25s %-20s %-10s %-10s %-10s %-15s %-10s\n",
                    "ID", "Name", "Location", "Phone", "Email", "Start Date", "Plan", "Price", "Attendance", "Loyalty", "Active"));
            for (GymMember member : members) {
                if (member instanceof RegularMember) {
                    RegularMember regular = (RegularMember) member;
                    writer.write(String.format("%-5d %-15s %-15s %-15s %-25s %-20s %-10s %-10.2f %-10d %-15.2f %-10b\n",
                            regular.getId(), regular.getName(), regular.getLocation(), regular.getPhone(), regular.getEmail(),
                            regular.getMembershipStartDate(), regular.getPlan(), regular.getPrice(), regular.getAttendance(),
                            regular.getLoyaltyPoints(), regular.isActiveStatus()));
                } else {
                    PremiumMember premium = (PremiumMember) member;
                    writer.write(String.format("%-5d %-15s %-15s %-15s %-25s %-20s %-10s %-10.2f %-10d %-15.2f %-10b\n",
                            premium.getId(), premium.getName(), premium.getLocation(), premium.getPhone(), premium.getEmail(),
                            premium.getMembershipStartDate(), "premium", premium.getPremiumCharge(), premium.getAttendance(),
                            premium.getLoyaltyPoints(), premium.isActiveStatus()));
                }
            }
            JOptionPane.showMessageDialog(this, "Saved to MemberDetails.txt!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving to file!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void readFromFile() {
        JFrame displayFrame = new JFrame("File Contents");
        displayFrame.setSize(600, 400);
        displayFrame.setLocationRelativeTo(this);
        JTextArea fileArea = new JTextArea();
        fileArea.setEditable(false);
        fileArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        displayFrame.add(new JScrollPane(fileArea));
        displayFrame.setVisible(true);

        try (BufferedReader reader = new BufferedReader(new FileReader("MemberDetails.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                fileArea.append(line + "\n");
            }
            JOptionPane.showMessageDialog(this, "Read from MemberDetails.txt!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error reading file!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private GymMember findMember(int id) {
        for (GymMember member : members) {
            if (member.getId() == id) {
                return member;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GymGUI().setVisible(true));
    }
}