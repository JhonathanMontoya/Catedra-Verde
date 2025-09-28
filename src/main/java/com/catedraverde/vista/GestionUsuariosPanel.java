package com.catedraverde.vista;
import com.catedraverde.dao.UsuarioDAO;
import com.catedraverde.modelo.Usuario;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
public class GestionUsuariosPanel extends JPanel {
    private javax.swing.JTable table;
    private DefaultTableModel model;
    public GestionUsuariosPanel() { initComponents(); loadData(); }
    private void initComponents() {
        setLayout(new BorderLayout());
        JLabel l = new JLabel("Gestión de Usuarios");
        add(l, BorderLayout.NORTH);
        model = new DefaultTableModel();
        table = new javax.swing.JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel bottom = new JPanel();
        JButton btnAdd = new JButton("Crear");
        JButton btnDel = new JButton("Eliminar");
        btnAdd.addActionListener(e -> crearUsuarioDialog());
        btnDel.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int id = (int) model.getValueAt(row,0);
                boolean ok = UsuarioDAO.eliminar(id);
                if (ok) JOptionPane.showMessageDialog(this, "Usuario eliminado");
                loadData();
            }
        });
        bottom.add(btnAdd); bottom.add(btnDel);
        add(bottom, BorderLayout.SOUTH);
    }
    private void crearUsuarioDialog() {
        JTextField nombre = new JTextField(20);
        JTextField correo = new JTextField(20);
        JTextField pass = new JTextField(20);
        String[] roles = {"usuario","admin"};
        JComboBox<String> rol = new JComboBox<>(roles);
        JPanel p = new JPanel(new GridLayout(0,1));
        p.add(new JLabel("Nombre:")); p.add(nombre);
        p.add(new JLabel("Correo:")); p.add(correo);
        p.add(new JLabel("Contraseña:")); p.add(pass);
        p.add(new JLabel("Rol:")); p.add(rol);
        int r = JOptionPane.showConfirmDialog(this, p, "Crear usuario", JOptionPane.OK_CANCEL_OPTION);
        if (r == JOptionPane.OK_OPTION) {
            Usuario u = new Usuario();
            u.setNombre(nombre.getText()); u.setCorreo(correo.getText()); u.setContrasena(pass.getText()); u.setRol((String)rol.getSelectedItem());
            String res = UsuarioDAO.crear(u);
            if ("OK".equals(res)) JOptionPane.showMessageDialog(this, "Usuario creado"); else JOptionPane.showMessageDialog(this, "Error: " + res);
            loadData();
        }
    }
    private void loadData() {
        model.setRowCount(0); model.setColumnCount(0);
        model.addColumn("ID"); model.addColumn("Nombre"); model.addColumn("Correo"); model.addColumn("Rol");
        List<Usuario> lista = UsuarioDAO.listar();
        for (Usuario u : lista) {
            model.addRow(new Object[]{u.getId(), u.getNombre(), u.getCorreo(), u.getRol()});
        }
    }
}
