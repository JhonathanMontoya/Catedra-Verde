package com.catedraverde.vista;

import src.main.java.com.catedraverde.vista.LoginFrame;
import javax.swing.*;
import java.awt.*;
import com.catedraverde.modelo.Usuario;

public class MainFrame extends JFrame {
    private Usuario usuario;
    private JPanel content;
    public MainFrame(Usuario u){
        this.usuario=u;
        init();
    }
    private void init(){
        setTitle("Cátedra Verde - " + (usuario!=null?usuario.getNombre():""));
        setSize(1000,650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setLayout(new BorderLayout());
        // sidebar
        JPanel sidebar=new JPanel(new BorderLayout());
        sidebar.setPreferredSize(new Dimension(220,10));
        sidebar.setBackground(new Color(18,92,52));
        // top logo + user
        JPanel top=new JPanel(); top.setOpaque(false); top.setLayout(new BoxLayout(top,BoxLayout.Y_AXIS));
        JLabel logo=new JLabel();
        try {
            logo.setIcon(new ImageIcon(getClass().getResource("/images/logo.png")));
        } catch (Exception ex) {
            logo.setText("Cátedra Verde");
            logo.setForeground(Color.WHITE);
        }
        JLabel name=new JLabel("Usuario: " + (usuario!=null?usuario.getNombre():""));
        name.setForeground(Color.WHITE); top.add(logo); top.add(Box.createRigidArea(new Dimension(0,6))); top.add(name);
        sidebar.add(top, BorderLayout.NORTH);
        // nav
        JPanel nav=new JPanel(); nav.setOpaque(false); nav.setLayout(new GridLayout(0,1,0,6));
        JButton bHome=new JButton("Inicio"); JButton bAct=new JButton("Actividades"); JButton bCont=new JButton("Contenido"); JButton bCal=new JButton("Calificaciones"); JButton bUsers=new JButton("Gestionar Usuarios"); JButton bLogout=new JButton("Cerrar sesión");
        nav.add(bHome); nav.add(bAct); nav.add(bCont); nav.add(bCal);
        if(usuario!=null && usuario.getRol()!=null && usuario.getRol().toLowerCase().contains("admin")) nav.add(bUsers);
        sidebar.add(nav, BorderLayout.CENTER);
        sidebar.add(bLogout, BorderLayout.SOUTH);
        add(sidebar, BorderLayout.WEST);
        // content panel (CardLayout)
        content = new JPanel(new CardLayout());
        add(content, BorderLayout.CENTER);
        // top bar with back
        JPanel topbar=new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnBack=new JButton("← Atrás"); btnBack.addActionListener(e-> showCard("home"));
        topbar.add(btnBack);
        content.add(topbar, "topbar");
        // panels
        HomePanel home=new HomePanel(usuario);
        ActividadesPanel act=new ActividadesPanel(usuario);
        ContenidoPanel cont=new ContenidoPanel(usuario);
        CalificacionesPanel cal=new CalificacionesPanel(usuario);
        GestionUsuariosPanel gu=new GestionUsuariosPanel();
        content.add(home,"home"); content.add(act,"actividades"); content.add(cont,"contenido"); content.add(cal,"calificaciones"); content.add(gu,"usuarios");
        CardLayout cl=(CardLayout)content.getLayout(); // set initial
        cl.show(content, "home");
        // actions
        bHome.addActionListener(e-> showCard("home"));
        bAct.addActionListener(e-> showCard("actividades"));
        bCont.addActionListener(e-> showCard("contenido"));
        bCal.addActionListener(e-> showCard("calificaciones"));
        bUsers.addActionListener(e-> showCard("usuarios"));
        bLogout.addActionListener(e-> { dispose(); new LoginFrame().setVisible(true); });
    }
    private void showCard(String name){ CardLayout cl=(CardLayout)content.getLayout(); cl.show(content,name); }
}
