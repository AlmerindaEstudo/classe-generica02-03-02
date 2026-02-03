
import javax.swing.JOptionPane;


public class TestePar {


public static void main (String args[]){

  Par<String,Integer> par = new Par<>("idade",25);
  JOptionPane.showMessageDialog(null, par);

  Par<Integer,Double> par2 = new Par<>(1,3.14);
  JOptionPane.showMessageDialog(null, par2);




}


    
}
