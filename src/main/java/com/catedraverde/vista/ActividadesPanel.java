package com.catedraverde.vista;
import javax.swing.*; import java.awt.*;
import javax.swing.table.DefaultTableModel;
import com.catedraverde.modelo.Usuario;
import com.catedraverde.dao.ActividadDAO;
import com.catedraverde.modelo.Actividad;
import java.util.List;
import java.util.Date;
public class ActividadesPanel extends JPanel {
    private Usuario usuario; private JTable table; private DefaultTableModel model;
    public ActividadesPanel(Usuario u){ this.usuario=u; init(); loadData(); }
    private void init(){ setLayout(new BorderLayout()); JLabel l=new JLabel("Actividades"); add(l, BorderLayout.NORTH); model=new DefaultTableModel(); table=new JTable(model); table.setEnabled(false); add(new JScrollPane(table), BorderLayout.CENTER); JPanel bottom=new JPanel(); JButton add=new JButton("Registrar actividad"); JButton del=new JButton("Eliminar"); add.addActionListener(e-> crearDialog()); del.addActionListener(e-> eliminar()); bottom.add(add); bottom.add(del); add(bottom, BorderLayout.SOUTH); }
    private void loadData(){ model.setRowCount(0); model.setColumnCount(0); model.addColumn("ID"); model.addColumn("Titulo"); model.addColumn("Descripcion"); model.addColumn("Fecha"); model.addColumn("UsuarioID"); List<Actividad> lista = usuario!=null && usuario.getRol()!=null && !usuario.getRol().toLowerCase().contains("admin")? ActividadDAO.listarPorUsuario(usuario.getId()): ActividadDAO.listarTodos(); for(Actividad a: lista) model.addRow(new Object[]{a.getId(), a.getTitulo(), a.getDescripcion(), a.getFecha(), a.getUsuarioId()}); }
    private void crearDialog(){ if(usuario==null){ JOptionPane.showMessageDialog(this,"Inicia sesión"); return;} JTextField titulo=new JTextField(30); JTextArea desc=new JTextArea(4,30); JPanel p=new JPanel(new GridLayout(0,1)); p.add(new JLabel("Titulo:")); p.add(titulo); p.add(new JLabel("Descripcion:")); p.add(new JScrollPane(desc)); int r=JOptionPane.showConfirmDialog(this,p,"Registrar actividad",JOptionPane.OK_CANCEL_OPTION); if(r==JOptionPane.OK_OPTION){ Actividad a=new Actividad(); a.setUsuarioId(usuario.getId()); a.setTitulo(titulo.getText()); a.setDescripcion(desc.getText()); a.setFecha(new Date()); String res = ActividadDAO.crear(a); if("OK".equals(res)) JOptionPane.showMessageDialog(this,"Actividad registrada"); else JOptionPane.showMessageDialog(this,"Error: " + res); loadData(); } }
    private void eliminar(){ int row = table.getSelectedRow(); if(row<0) return; int id=(int)model.getValueAt(row,0); boolean ok=ActividadDAO.eliminar(id); if(ok) JOptionPane.showMessageDialog(this,"Actividad eliminada"); loadData(); }
}
