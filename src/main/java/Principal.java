



import javax.swing.JOptionPane;
public class Principal {

    public static void main(String[] args) {
        String name;
        int age;
        name = JOptionPane.showInputDialog("insira seu nome: ");
        age = Integer.parseInt(JOptionPane.showInputDialog("digite sua idade: "));
        if((age >=15 && age <= 25)){
            JOptionPane.showMessageDialog(null,name + " ACEITO");
        }else{
            JOptionPane.showMessageDialog(null,name + " NEGADO");
            
        }
    }
}