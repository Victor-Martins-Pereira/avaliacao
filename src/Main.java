import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        Cliente cliente01 = new Cliente("Victor","12345678912","213215465489");

        Conta_Bancaria conta01 = new Conta_Bancaria(123, cliente01, 500, 5000 );
        System.out.println("Valor conta de "+ conta01.getCliente().nome + " = " + conta01.getSaldo());
        System.out.print("Quanto deseja DEPOSITAR: ");
        conta01.setDeposito(sc.nextDouble());
        System.out.println(conta01.depositar());
        System.out.print("Quanto deseja SACAR: ");
        conta01.setSaque(sc.nextDouble());
        System.out.println(conta01.sacar());
        System.out.println("saldo ATUAL = " + conta01.exibirSaldo());

        System.out.println("--------------------------------");
        Cliente cliente02 = new Cliente("João","1234587654","465489");
        ContaEspecial conta02 = new ContaEspecial(321, cliente02, 1000, 2500);
        System.out.println("Valor conta de "+ conta02.getCliente().nome + " = " + conta02.getSaldo());
        System.out.print("Quanto deseja DEPOSITAR: ");
        conta02.setDeposito(sc.nextDouble());
        System.out.println(conta02.depositar());
        System.out.print("Quanto deseja SACAR: ");
        conta02.setSaque(sc.nextDouble());
        System.out.println(conta02.sacar());
        System.out.println("saldo ATUAL = " + conta02.exibirSaldo());
        System.out.println("Saldo Com Juros = " + conta02.aplicarJuros());

        System.out.println("--------------------------------");
        Cliente cliente03 = new Cliente("Pedro","154897651","5465615615489");
        ContaEspecial contaEspecial = new ContaEspecial(258, cliente03, 3000, 4000);
        System.out.println("Valor conta de "+ contaEspecial.getCliente().nome + " = " + contaEspecial.getSaldo());
        System.out.println("Saldo Com Juros = " + contaEspecial.aplicarJuros());

    }
}