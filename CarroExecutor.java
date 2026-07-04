import javax.swing.JOptionPane;

public class CarroExecutor {
    public void executar() {
        // Criar os objetos (criar os carros)
        Carro uno = new Carro();
        uno.aro = 14;
        uno.motor = 3.5;
        uno.marca = "Fiat";
        uno.isEletrico = false;
        uno.modelo = "Uno com escada";
        uno.cor = "Claro";

        System.out.println("Aro: " + uno.aro);
        System.out.println("Motor: " + uno.motor);
        System.out.println("Marca: " + uno.marca);
        System.out.println("É elétrico? " + (uno.isEletrico ? "Sim" : "Não"));
        System.out.println("Modelo: " + uno.modelo);
        System.out.println("Cor: " + uno.cor);

        // Carro foi modificado e preciso atualizar modelo:
        uno.modelo = "Uno com escada dupla";
        uno.motor = 7.0;
        uno.cor = "Relampago do Marquinhos";

        // Criar objeto para perguntar para o usuário os dados
        Carro carro1 = new Carro();
        carro1.modelo = JOptionPane.showInputDialog("Digite o modelo do carro:");
        carro1.cor = JOptionPane.showInputDialog("Digite a cor do carro:");
        carro1.isEletrico = JOptionPane.showConfirmDialog(null, "O carro é elétrico? [true/false]") == JOptionPane.YES_OPTION;
        carro1.motor = Double.parseDouble(JOptionPane.showInputDialog("Digite a potência do motor:"));
        carro1.aro = Integer.parseInt(JOptionPane.showInputDialog("Digite o tamanho do aro:"));
        carro1.marca = JOptionPane.showInputDialog("Digite a marca do carro:");

        JOptionPane.showMessageDialog(null, "=== Dados do Carro ===\n" +
                "Modelo: " + carro1.modelo + "\n" +
                "Cor: " + carro1.cor + "\n" +
                "É elétrico? " + (carro1.isEletrico ? "Sim" : "Não") + "\n" +
                "Potência do motor: " + carro1.motor + "\n" +
                "Tamanho do aro: " + carro1.aro + "\n" +
                "Marca: " + carro1.marca);
    }
}
