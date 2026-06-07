package studyvault;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginFrame extends JFrame {

    private JTextField usernameField;

    private JPasswordField passwordField;

    private JButton loginButton;

    private JButton registerButton;

    public LoginFrame() {

        setTitle("StudyVault - Login");

        setSize(450,300);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        JLabel title =
                new JLabel(
                        "StudyVault Login",
                        SwingConstants.CENTER
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        20
                )
        );

        add(title, BorderLayout.NORTH);

        JPanel form =
                new JPanel(
                        new GridLayout(
                                5,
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

        form.add(
                new JLabel("Username")
        );

        usernameField =
                new JTextField();

        form.add(usernameField);

        form.add(
                new JLabel("Password")
        );

        passwordField =
                new JPasswordField();

        form.add(passwordField);

        loginButton =
                new JButton("Login");

        registerButton =
                new JButton("Register");

        form.add(loginButton);

        form.add(registerButton);

        add(form, BorderLayout.CENTER);

        loginButton.addActionListener(
                e -> loginUser()
        );

        registerButton.addActionListener(
                e -> {

                    dispose();

                    new RegisterFrame();
                }
        );

        setVisible(true);
    }

    private void loginUser() {

        String username =
                usernameField.getText().trim();

        String password =
                new String(
                        passwordField.getPassword()
                );

        if(username.isEmpty()
                || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter Username and Password"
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
                    "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, username);

            ps.setString(2, hashedPassword);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Login Successful"
                );

                dispose();

                // Dashboard later
                // new Dashboard(username);

                new Dashboard(username);

            }
            else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Username or Password"
                );
            }

            con.close();

        }
        catch(Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Database Error"
            );

            e.printStackTrace();
        }
    }
}