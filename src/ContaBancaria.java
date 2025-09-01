public class ContaBancaria {

    private  String titular;
    private double saldo;

    public ContaBancaria() {
    }


    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double depositar(double valor){

        this.saldo = this.saldo + valor;

        return saldo;
    }
    public double sacar(double valor){
        if(saldo - valor < 0){
            System.out.println("Não possui saldo suficiente");
        }else {

            this.saldo = saldo - valor;

        }
        return saldo;
    }
    public void exibirSaldo(){
        System.out.println("titular : "+ this.titular);
        System.out.println("seu saldo atual é : " + this.saldo);

    }
}
