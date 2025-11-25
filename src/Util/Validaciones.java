/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Util;
import javax.swing.JOptionPane;

/**
 *
 * @author SISTEMAS3
 */
public class Validaciones {
    //VALIDAR UN SOLO CAMPO VACIO
    public static boolean validarCampoVacio (String valor, String mensaje){
        if (valor == null || valor.trim().isEmpty()){
        JOptionPane.showMessageDialog(null,mensaje);
        return false;
    }
        return true;
    }
    //VALIDAR LONGITUD DE UN CAMPO
    public static boolean validarLongitudCampo (String valor, int min, String mensaje){
        if (valor == null||valor.length()<min){
            JOptionPane.showMessageDialog(null,mensaje);
            return false;
        }
        return true;
    }
    //VALIDA TODOS LOS CAMPOS DE UN FORMULARIO
    public static boolean validarCamposVacios(String[]  valores, String mensaje){
        for (String valor : valores){
            if (valor== null|| valor.trim().isEmpty()){
                JOptionPane.showMessageDialog(null,mensaje);
                return false;
            }
        }
        return true;
    }
    //VALIDAR SI ES UN CORREO ELECTRONICO
    public static boolean validarCorreo(String correo){
        String regex = "˄[\\w-\\.]+@([\\w*]+\\.)+[\\w-]{2,4}$";
        if (!correo.matches(regex)){
            JOptionPane.showMessageDialog(null,"Correo electronico no válido.");
            return false;
        }
        return true;
    }
    //VALIDAR QUE SEA SOLO LETRAS
    public static boolean validarSoloLetras(String texto, String campo){
        if (!texto.matches("[a-zA-Z]+")){
            JOptionPane.showMessageDialog(null,campo+"solo puede contener letras");
            return false;
        }
        return true;
    }
    //VALIDA EL COMBOBOX
    public static boolean validarComboBox(String rol, String mensaje){
        if (rol==null||rol.equals("Seleccione una opcion")){
            JOptionPane.showMessageDialog(null, mensaje);
            return false;
        }
        return true;
    }
}
