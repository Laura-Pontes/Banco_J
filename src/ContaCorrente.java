class ContaCorrente extends Conta implements Tributavel {

    private double taxa = 20.0;

    public ContaCorrente(String titular, double saldoInicial){
        super(titular, saldoInicial);
    }
    @Override
    public void calcularRendimento(){
        saldo -= taxa;
    }
    @Override
    public double calcularTributo(){
        return saldo *0.0.; // imposto
    }
}
