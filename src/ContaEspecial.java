public class ContaEspecial extends  Conta_Bancaria{
    double taxaJuros = 10;

    public ContaEspecial(int numero, Cliente cliente, double saldo, double limite) {
        super(numero, cliente, saldo, limite);
    }

    public double aplicarJuros() {
        double valor = getSaldo() * (this.taxaJuros/100);
        return valor;
    }

}
