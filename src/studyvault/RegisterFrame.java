package studyvault;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegisterFrame extends JFrame {

    private JTextField usernameField;

    private JPasswordField passwordField;

    private JPasswordField confirmField;

    private JButton registerButton;

    private JButton loginButton;

    public RegisterFrame() {

        setTitle("StudyVault - Register");

        setSize(450, 350);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        JLabel title =
                new JLabel(
                        "StudyVault Registration",
                        SwingConstants.CENTER
                );

        title.setFont(
                new Font("Arial",
                        Font.BOLD,
                        20)
        );

        add(title, BorderLayout.NORTH);

        JPanel form =
                new JPanel(
                        new GridLayout(
                                6,
                                2,
                                10,
                                10
                        )
                );

        form.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        20,
                        20
                )
        );

        form.add(new JLabel("Username"));

        usernameField =
                new JTextField();

        form.add(usernameField);

        form.add(new JLabel("Password"));

        passwordField =
                new JPasswordField();

        form.add(passwordField);

        form.add(new JLabel("Confirm Password"));

        confirmField =
                new JPasswordField();

        form.add(confirmField);

        registerButton =
                new JButton("Register");

        loginButton =
                new JButton("Registration Successful");

        form.add(registerButton);

        form.add(loginButton);

        add(form, BorderLayout.CENTER);

        registerButton.addActionListener(
                e -> registerUser()
        );

        loginButton.addActionListener(
                e -> {

                    dispose();

                    new LoginFrame();
                }
        );

        setVisible(true);
    }

    private void registerUser() {

        String username =
                usernameField.getText().trim();

        String password =
                new String(
                        passwordField.getPassword()
                );

        String confirm =
                new String(
                        confirmField.getPassword()
                );

        if (username.isEmpty()
                || password.isEmpty()
                || confirm.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "All fields are required"
            );

            return;
        }

        if (!password.equals(confirm)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Passwords do not match"
            );

            return;
        }

        String hashedPassword =
                PasswordUtil.hashPassword(
                        password
                );

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "INSERT INTO users(username,password) VALUES(?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, username);

            ps.setString(2, hashedPassword);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Registration Successful"
                );

                dispose();

                new LoginFrame();
            }

            con.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Username already exists"
            );
        }
    }
}