/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tienda_virtual;

/**
 *
 * @author Pc
 */
public class Tienda_Virtual {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        //Iniciar la ventana desde el main
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LoginForm().setVisible(true);
            }
        });
    }
    
}
