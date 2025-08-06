public class Conta_Bancaria {
    int numero;
    Cliente cliente;
    double saldo;
    double limite;
    double saldoAtualizado;
    double deposito;
    double saque;

    public double getDeposito() {
        return deposito;
    }

    public void setDeposito(double deposito) {
        this.deposito = deposito;
    }

    public double getSaque() {
        return saque;
    }

    public void setSaque(double saque) {
        this.saque = saque;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Conta_Bancaria (int numero, Cliente cliente, double saldo, double limite){
        this.numero = numero;
        this.cliente = cliente;
        this.saldo = saldo;
        this.limite = limite;
    }

    public double depositar (){
        saldoAtualizado = getSaldo() + deposito;
        return saldoAtualizado;
    }

    public double sacar (){
        saldoAtualizado = saldoAtualizado - saque;
        return saldoAtualizado;
    }

    public double exibirSaldo (){
        return saldoAtualizado;
    }

}

