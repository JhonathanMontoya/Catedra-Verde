package src.main.java.com.catedraverde.vista;

import javax.swing.*;
import com.catedraverde.dao.UsuarioDAO;
import com.catedraverde.modelo.Usuario;
import com.catedraverde.vista.MainFrame;
import java.awt.*;
import src.main.java.com.catedraverde.vista.RegistroFrame;

public class LoginFrame extends JFrame {
    public LoginFrame(){
        init();
    }

    private void init(){
        setTitle("Cátedra Verde - Login");
        setSize(420,260);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6,6,6,6);

        JLabel l1 = new JLabel("Correo:");
        JLabel l2 = new JLabel("Contraseña:");
        JTextField correo = new JTextField(20);
        JPasswordField pass = new JPasswordField(20);

        JButton btn = new JButton("Entrar");
        btn.addActionListener(e -> {
            String email = correo.getText().trim();
            String pw = new String(pass.getPassword());
            Usuario u = UsuarioDAO.autenticar(email, pw);
            if (u != null) {
                SwingUtilities.invokeLater(() -> {
                    MainFrame mf = new MainFrame(u);
                    mf.setVisible(true);
                });
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Credenciales incorrectas");
            }
        });

        JButton btnRegistro = new JButton("Registrarse");
        btnRegistro.addActionListener(e -> {
            SwingUtilities.invokeLater(() -> {
                RegistroFrame rf = new RegistroFrame();
                rf.setVisible(true);
            });
        });

        // Agregar los componentes al panel
        c.gridx = 0; c.gridy = 0; p.add(l1, c);
        c.gridx = 1; p.add(correo, c);

        c.gridx = 0; c.gridy = 1; p.add(l2, c);
        c.gridx = 1; p.add(pass, c);

        c.gridx = 1; c.gridy = 2; p.add(btn, c);

        c.gridx = 1; c.gridy = 3; p.add(btnRegistro, c);

        add(p);
    }
}
