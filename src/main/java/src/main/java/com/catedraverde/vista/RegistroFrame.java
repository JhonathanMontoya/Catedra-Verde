/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.main.java.com.catedraverde.vista;

/**
 *
 * @author jhona
 */
import javax.swing.*;
import java.awt.*;
import com.catedraverde.dao.UsuarioDAO;
import com.catedraverde.modelo.Usuario;

public class RegistroFrame extends JFrame {

    public RegistroFrame() {
        init();
    }

    private void init() {
        setTitle("Registro de Usuario");
        setSize(420, 320);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE); // se cierra solo esta ventana
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);

        JLabel l1 = new JLabel("Nombre:");
        JLabel l2 = new JLabel("Correo:");
        JLabel l3 = new JLabel("Contraseña:");
        JLabel l4 = new JLabel("Rol:");

        JTextField txtNombre = new JTextField(20);
        JTextField txtCorreo = new JTextField(20);
        JPasswordField txtPass = new JPasswordField(20);
        JComboBox<String> comboRol = new JComboBox<>(new String[]{"usuario", "admin"});

        JButton btnRegistrar = new JButton("Registrar");

        btnRegistrar.addActionListener(e -> {
            String nombre = txtNombre.getText().trim();
            String correo = txtCorreo.getText().trim();
            String pass = new String(txtPass.getPassword());
            String rol = (String) comboRol.getSelectedItem();

            if (nombre.isEmpty() || correo.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
                return;
            }

            Usuario nuevo = new Usuario(0, nombre, correo, pass, rol);
            String res = UsuarioDAO.crear(nuevo);

            if ("OK".equals(res)) {
                JOptionPane.showMessageDialog(this, "Usuario registrado con éxito.");
                dispose(); // cerrar ventana tras registrar
            } else {
                JOptionPane.showMessageDialog(this, "Error: " + res);
            }
        });

        // Layout
        c.gridx = 0; c.gridy = 0; panel.add(l1, c);
        c.gridx = 1; panel.add(txtNombre, c);

        c.gridx = 0; c.gridy = 1; panel.add(l2, c);
        c.gridx = 1; panel.add(txtCorreo, c);

        c.gridx = 0; c.gridy = 2; panel.add(l3, c);
        c.gridx = 1; panel.add(txtPass, c);

        c.gridx = 0; c.gridy = 3; panel.add(l4, c);
        c.gridx = 1; panel.add(comboRol, c);

        c.gridx = 1; c.gridy = 4; panel.add(btnRegistrar, c);

        add(panel);
    }
}
