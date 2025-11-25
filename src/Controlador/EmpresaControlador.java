package Controlador;

import Modelo.Empresa;
import Modelo.EmpresaDAO;
import Vista.VistaEmpresa;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;


public class EmpresaControlador {
    VistaEmpresa vista = new VistaEmpresa();
    Empresa p = new Empresa();
    EmpresaDAO control = new EmpresaDAO();
    DefaultTableModel modelo = new DefaultTableModel();
    
    public EmpresaControlador (VistaEmpresa v){
        this.vista=v;
        this.vista.btnListar.addActionListener((ActionListener) this);
        this.vista.btnGuardar.addActionListener((ActionListener) this);
        this.vista.btnEditar.addActionListener((ActionListener) this);
        this.vista.btnActualizar.addActionListener((ActionListener) this);
        this.vista.btnEliminar.addActionListener((ActionListener) this);
    }
    
    public void actionPerformed(ActionEvent e) {
        //PARA LISTAR
        if (e.getSource() == vista.btnListar) {
            listar(vista.tabla);
        }
        //PARA AGREGAR
        if (e.getSource() == vista.btnGuardar){
            agregar();
        }
        //PARA EDITAR
        if (e.getSource() == vista.btnEditar){
            editar();
        }
        //PARA ACTUALIZAR
        if (e.getSource() == vista.btnActualizar){
            actualizar();
            listar(vista.tabla);
        }
        //PARA ELIMINAR
        if (e.getSource()== vista.btnEliminar){
            eliminar();
            listar (vista.tabla);
        }
    }
    public void agregar(){
        String nombre = vista.txtNombre.getText();
        String nit = vista.txtNit.getText();
        String direccion = vista.txtDireccion.getText();
        String telefono = vista.txtTelefono.getText();
        String correo = vista.txtCorreo.getText();
        String fecharegistro = vista.txtFechaRegistro.getText();
        String estado = vista.cmbEstado.getSelectedItem().toString();
        
        p.setNombre(nombre);
        p.setNit(nit);
        p.setDireccion(direccion);
        p.setTelefono(telefono);
        p.setCorreo(correo);
        p.setFecharegistro(fecharegistro);
        p.setEstado(estado);
        
        int r=control.agregarDAO(p);
        if (r==1){
            
            JOptionPane.showMessageDialog(vista, "Empresa Agregada Correctamente");
        }else{
            JOptionPane.showMessageDialog(vista, "ERROR!!!");

        }
    }
    
    public void listar(JTable tabla) {
        modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        List<Empresa> lista = control.listar();
        Object[] object = new Object[8];
        for (int i = 0; i < lista.size(); i++) {
            object[0] = lista.get(i).getId();
            object[1] = lista.get(i).getNombre();
            object[2] = lista.get(i).getNit();
            object[3] = lista.get(i).getDireccion();
            object[4] = lista.get(i).getTelefono();
            object[5] = lista.get(i).getCorreo();
            object[6] = lista.get(i).getFecharegistro();
            object[7] = lista.get(i).getEstado();
            modelo.addRow(object);
        }
        vista.tabla.setModel(modelo);
    }
    
    public void actualizar (){
        int id= Integer.parseInt (vista.txtId.getText());
        String nombre = vista.txtNombre.getText();
        String nit = vista.txtNit.getText();
        String direccion = vista.txtDireccion.getText();
        String telefono = vista.txtTelefono.getText();
        String correo = vista.txtCorreo.getText();
        String fecharegistro = vista.txtFechaRegistro.getText();
        String estado = vista.cmbEstado.getSelectedItem().toString();
        p.setId(id);
        p.setNombre(nombre);
        p.setNit(nit);
        p.setDireccion(direccion);
        p.setTelefono(telefono);
        p.setCorreo(correo);
        p.setFecharegistro(fecharegistro);
        p.setEstado(estado);
        int r = control.Actualizar(p);
        if (r==1){
           JOptionPane.showMessageDialog(vista, "Empresa actualizada");
        } else {
            JOptionPane.showMessageDialog(vista, "ERROR!");
        }
           
    }
    
    public void editar (){
        int fila = vista.tabla.getSelectedRow();
        if (fila == -1){
        JOptionPane.showMessageDialog(vista, "Tiene que seleccionar una fila");
    }   else {
        int id= Integer.parseInt((String)vista.tabla.getValueAt(fila,0).toString());
        String nombre = (String) vista.tabla.getValueAt(fila,1);
        String nit = (String) vista.tabla.getValueAt(fila,2);
        String direccion = (String) vista.tabla.getValueAt(fila,3);
        String telefono = (String) vista.tabla.getValueAt(fila,4);
        String correo = (String) vista.tabla.getValueAt(fila,5);
        String fecharegistro = (String) vista.tabla.getValueAt(fila,6);
        //para rol
        String estado = vista.tabla.getValueAt(fila, 7).toString();
        
        vista.txtId.setText(""+id);
        vista.txtNombre.setText(nombre);
        vista.txtNit.setText(nit);
        vista.txtDireccion.setText(direccion);
        vista.txtTelefono.setText(telefono);
        vista.txtCorreo.setText(correo);
        vista.txtFechaRegistro.setText(fecharegistro);
        vista.cmbEstado.setSelectedItem(estado);
        }
    }
    
    public void eliminar(){
        int fila = vista.tabla.getSelectedRow();
    if (fila == -1){
        JOptionPane.showMessageDialog(vista, "Tiene que seleccionar una fila");
    } else {
        int id= Integer.parseInt((String)vista.tabla.getValueAt(fila,0).toString());
        control.eliminar(id);
        JOptionPane.showMessageDialog(vista, "Empresa eliminado exitosamente");
        }
    }
    
  
}
