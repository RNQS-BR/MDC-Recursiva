
package view;
import javax.swing.JOptionPane;
import controller.Metodos;
public class Principal {
    public static void main(String[] args){
        Metodos m = new Metodos();
        int x;
        int y;
        do{
           x = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero: "));
        }while(x<0);
        
        do{
         y = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero: "));
        }while(y<0);
        
        System.out.println(m.MDC(x, y));        
    }
}
