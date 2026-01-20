package gui;

import enums.Roles;
import exceptions.HorseNotFoundException;
import exceptions.StableFullException;
import horseStableSystem.Stable;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Optional;

import static credentials.Credentials.checkCredentials;

public class Window extends JFrame implements ActionListener {
    private JPanel loginPanel;
    private JTextField loginField;
    private JPasswordField passwordField;
    private JLabel loginLabel, passwordLabel;
    private JButton loginButton;
    private List<Stable> stables;

    public Window(String title, List<Stable> allStables){

        // opcje dla panelu
        loginPanel = new JPanel();
        loginPanel.setLayout(new BoxLayout(loginPanel,BoxLayout.Y_AXIS));
        loginPanel.setBorder(BorderFactory.createLineBorder(Color.black));
        loginPanel.setVisible(true);

        this.stables = allStables;

        // opcje okna
        setSize(900,600);
        setContentPane(loginPanel);
        setTitle(title);

        // pola dla logowania: pola tekstowe, etykiety do nich i przycisk
        loginField = new JTextField(30); // pole na 30 znakow
        loginField.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginField.setMaximumSize(new Dimension(200,30));
        loginField.setEditable(true);

        passwordField = new JPasswordField(30);
        passwordField.setAlignmentX(Component.CENTER_ALIGNMENT);
        passwordField.setMaximumSize(new Dimension(200,30));
        passwordField.setEditable(true);

        loginLabel = new JLabel("Login: ");
        loginLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        passwordLabel = new JLabel("Password: ");
        passwordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        loginButton = new JButton("Zaloguj");
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.addActionListener(this);

        // dodawanie elementow do panelu
        loginPanel.add(Box.createVerticalGlue());

        loginPanel.add(loginLabel);
        loginPanel.add(Box.createVerticalStrut(5));
        loginPanel.add(loginField);
        loginPanel.add(Box.createVerticalStrut(10));

        loginPanel.add(passwordLabel);
        loginPanel.add(Box.createVerticalStrut(5));
        loginPanel.add(passwordField);
        loginPanel.add(Box.createVerticalStrut(20));

        loginPanel.add(loginButton);

        loginPanel.add(Box.createVerticalGlue());

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == loginButton){
            String login = loginField.getText();
            String password = new String(passwordField.getPassword());

            Optional<Roles> role = checkCredentials(login, password);
            if(role.isPresent()){
                loginPanel.removeAll();
                JPanel newPanel = new JPanel();

                if(role.get() == Roles.USER)
                    newPanel = new UserPanel(login, stables);
                else if(role.get() == Roles.ADMIN) {
                    try {
                        newPanel = new AdminPanel(login, stables);
                    } catch (HorseNotFoundException ex) {
                        throw new RuntimeException(ex);
                    } catch (StableFullException ex) {
                        throw new RuntimeException(ex);
                    }
                }

                setContentPane(newPanel); // ustaw nowy panel
                revalidate(); // przelicz layout
                repaint();    // odśwież okno
            }
            else{
                JOptionPane.showMessageDialog(this, "Błędny login lub hasło!");
            }
        }
    }
}