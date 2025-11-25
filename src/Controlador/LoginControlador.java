package Controlador;

import java.awt.event.ActionEvent;
import Modelo.LoginDAO;
import Modelo.Usuarios;
import Vista.VistaMenu;
import Vista.LOGIN2;

import Modelo.LoginDAO;

import Modelo.LoginDAO;
import Util.Validaciones;
import Vista.LOGIN2;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class LoginControlador implements ActionListener{
    LOGIN2 vista = new LOGIN2();
    LoginDAO dao = new LoginDAO();
public LoginControlador(LOGIN2 vista){
       this.vista = vista;
       this.dao = new LoginDAO();
       this.vista.btnLogin.addActionListener(this);
           
   }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==vista.btnLogin){
       String Usuarios = vista.txtNombre.getText();
       String contraseña = new String(vista.txtContraseña.getText());
       //VALIDACIONES
       if(!Validaciones.validarCampoVacio(Usuarios,"El usario no puede estar vacio")){
           return;
       }
       
       
           
           
       Usuarios u = dao.login(Usuarios,contraseña);
       if(u !=null){
           VistaMenu v = new VistaMenu();
           v.setVisible(true);
           v.setLocationRelativeTo(v);
           vista.dispose();
           
       }else{
           JOptionPane.showMessageDialog(vista, "Usuarios o contraseñas incorectos");
            }
       }
    }
    
   }
