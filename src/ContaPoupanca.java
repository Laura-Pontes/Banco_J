class ContaPoupanca extends Conta {

    private double rendimento = 0.05;

    public ContaPoupanca(String titular, double saldoInicial){
        super(titular, saldoInicial);
    }
    @Override
    public void calcularRendimento(){
        saldo += saldo * rendimento;
    }
}
