import javax.sound.midi.Soundbank;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);

        ContaBancaria contaBancaria = new ContaBancaria();

        System.out.println("insira o nome do titular da conta :");
        String titular = scanner.nextLine();
        contaBancaria.setTitular(titular);

        System.out.println("deposite um valor na conta :");
        double saldo = scanner.nextDouble();
        contaBancaria.depositar(saldo);

        System.out.println("SAQUE UM VALOR DA CONTA :");
        double saque = scanner.nextDouble();
        contaBancaria.sacar(saque);


        contaBancaria.exibirSaldo();




    }
}