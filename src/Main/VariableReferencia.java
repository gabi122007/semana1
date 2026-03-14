package Main;
import javax.swing.*;
import java.util.Scanner;

public class VariableReferencia {
    public static void main(String[] args) {
        String nombre = JOptionPane.showInputDialog("Dime tu nombre: ");
        String mensaje = "Hola " + nombre;

        JOptionPane.showMessageDialog(null,  mensaje+" " +"Bienvenido a la UAM");
    }
}
