/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package itr;
import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JLabel;
        
/**
 *
 * @author Alumnos
 */
public class HolaMundoGrafico extends JFrame{
    public JLabel etiqueta;
    
    public HolaMundoGrafico(){
        this.setTitle("Para cambiar el titulo");
        this.setSize(400,400);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        this.getContentPane().setLayout(null);
        this.getContentPane().setBackground(Color.white);
        
        etiqueta=new JLabel ("Hola mundo");
        etiqueta.setBackground(Color.RED);
        etiqueta.setBounds(40,40,80,80);
        etiqueta.setOpaque(true);
        this.getContentPane().add(etiqueta);
    }
    

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
}
