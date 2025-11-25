package Controlador;
import Modelo.Productos;
import Modelo.ProductosDAO;
import Vista.VistaProductos;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class ProductosControlador implements ActionListener {
    VistaProductos vista = new VistaProductos();
    Productos p = new Productos();
    ProductosDAO control = new ProductosDAO();
    DefaultTableModel modelo = new DefaultTableModel();
    
    public ProductosControlador (VistaProductos v){
        this.vista=v;
        this.vista.btnListar.addActionListener(this);
        this.vista.btnGuardar.addActionListener(this);
        this.vista.btnEditar.addActionListener(this);
        this.vista.btnActualizar.addActionListener(this);
        this.vista.btnEliminar.addActionListener(this);

    }
    
    @Override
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
        int precio = Integer.parseInt(vista.txtPrecio.getText());
        
        p.setNombre(nombre);
        p.setPrecio(precio);
      
        int r=control.agregarDAO(p);
        if (r==1){
            
            JOptionPane.showMessageDialog(vista, "Precio Agregado Correctamente");
        }else{
            JOptionPane.showMessageDialog(vista, "ERROR!!!");

        }
    }
    
    
    public void listar(JTable tabla) {
        modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        List<Productos> lista = control.listar();
        Object[] object = new Object[5];
        for (int i = 0; i < lista.size(); i++) {
            object[0] = lista.get(i).getId();
            object[1] = lista.get(i).getNombre();
            object[2] = lista.get(i).getPrecio();
            
            
            modelo.addRow(object);
        }
        vista.tabla.setModel(modelo);
    }
    
    public void actualizar (){
        int id= Integer.parseInt (vista.txtId.getText());
        String nombre = vista.txtNombre.getText();
        int precio = Integer.parseInt(vista.txtPrecio.getText());
        
        p.setId(id);
        p.setNombre(nombre);
        p.setPrecio(precio);
        
        int r = control.Actualizar(p);
        if (r==1){
           JOptionPane.showMessageDialog(vista, "Producto actualizado");
        } else {
            JOptionPane.showMessageDialog(vista, "ERROR!");
        }
           
    }
    
    public void editar (){
        int fila = vista.tabla.getSelectedRow();
        if (fila == -1){
        JOptionPane.showMessageDialog(vista, "Tiene que seleccionar una fila");
    }   else {
        String nombre = (String) vista.tabla.getValueAt(fila,1);
        String precio = String.valueOf(vista.tabla.getValueAt(fila,2)) ;
       
        vista.txtNombre.setText(nombre);
        vista.txtPrecio.setText(precio);
        }
    }
    
    public void eliminar(){
        int fila = vista.tabla.getSelectedRow();
    if (fila == -1){
        JOptionPane.showMessageDialog(vista, "Tiene que seleccionar una fila");
    } else {
        int id= Integer.parseInt((String)vista.tabla.getValueAt(fila,0).toString());
        control.eliminar(id);
        JOptionPane.showMessageDialog(vista, "Producto eliminado exitosamente");
        }
    }
    
    
    
}
