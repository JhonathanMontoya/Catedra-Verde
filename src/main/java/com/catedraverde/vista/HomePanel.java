package com.catedraverde.vista;
import javax.swing.*; import java.awt.*;
import com.catedraverde.modelo.Usuario;
public class HomePanel extends JPanel {
    public HomePanel(Usuario u){ setLayout(new BorderLayout()); JLabel l=new JLabel("Bienvenido a Cátedra Verde", SwingConstants.CENTER); add(l, BorderLayout.CENTER); if(u!=null){ JLabel info=new JLabel("Usuario: " + u.getNombre() + " (" + u.getRol() + ")", SwingConstants.CENTER); add(info, BorderLayout.SOUTH);} }
}
