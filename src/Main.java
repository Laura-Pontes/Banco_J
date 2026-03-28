//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Banco banco = new Banco();

        int opcao = -1;

        Gerente gerente = new Gerente("admin", "1234");

        while(opcao !=0){

            System.out.println("\n------Banco Java------");
            System.out.println("1 - Criar Conta");
            System.out.println("2 - Listar Contas");
            System.out.println("3 - Depositar");
            System.out.println("4 - Sacar");
            System.out.println("5 - Transferir");
            System.out.println("6 - Ver Saldo");
            System.out.println("7 - Calcular Tributo");
            System.out.println("8 - Login Gerente");
            System.out.println("0 - Sair");
            System.out.println("Escolha uma Opção de acordo com o número: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao){

                case 1:

                    System.out.print("Nome do titular: ");
                    String nome = scanner.nextLine();

                    System.out.print("Saldo inicial: ");
                    double saldo = scanner.nextDouble();

                    System.out.println("Tipo de conta:");
                    System.out.println("1 - Corrente");
                    System.out.println("2 - Poupança");
                    int tipo = scanner.nextInt();

                    Conta novaConta;

                    if(tipo == 1){
                        novaConta = new ContaCorrente(nome, saldo);
                    } else{
                        novaConta = new ContaPoupanca(nome, saldo);
                    }
                    banco.criarConta(novaConta);
                    System.out.println("Conta criada!");
                    break;

                case 2:

                    banco.listarContas();
                    break;

                case 3:

                    System.out.print("Número da conta: ");
                    int contaDep = scanner.nextInt();
                    conta contaDeposito = banco.buscarConta(contaDep);

                    if(contaDeposito != null){
                        System.out.print("Valor do depósito: ");
                        double valor = scanner.nextDouble();
                        contaDeposito.depositar(valor);
                    }else{
                        System.out.print("Conta não encontrada!");
                    }
                    break;

                case 4:
                    System.out.print("Número da conta: ");
                    int contaSaque = scanner.nextInt();
                    Conta contaSacar = banco.buscarConta(contaSaque);

                    if (contaSacar != null){
                        System.out.println("Valor do saque: ");
                        double valor = scanner.nextDouble();
                        contaSacar.sacar(valor);
                    }else{
                        System.out.println("Conta não encontrada");
                    }
                    break;

                case 5:

                    System.out.println("Conta de origem: ");
                    int origem = scanner.nextInt();
                    System.out.print("Conta de destino: ");
                    int destino = scanner.nextInt();

                    conta contaOrigem = banco.buscarConta(origem);
                    conta contaDestino= banco.buscarConta(destino);

                    if(contaOrigem != null && contaDestino!= null){
                        System.out.print("Valor da transferencia: ");
                        double valor = scanner.nextDouble();
                        contaOrigem.sacar(valor);
                        contaDestino.depositar(valor);
                        System.out.println("Transferencia realizada!");
                    }else{
                        System.out.println("Operação inválida");
                    }
                    break;

                case 6:
                    System.out.print("Número da conta: ");
                    int contaSaldo = scanner.nextInt();
                    conta contaConsulta = banco.buscarConta(contaSaldo);

                    if(contaConsulta != null){
                        contaConsulta.exibirDados();
                    }else{
                        System.out.println("Operação inválida");
                    }
                    break;

                case 7:
                    CalculadoraDeImposto calc = new CalculadoraDeImposto();
                    for (Conta c : banco.contas) {
                        if (c instanceof Tributavel){
                            calc.registrar((Tributavel)c);
                        }
                    }
                    System.out.println("Tributos: R$" +calc.getTotalImposto());

                    break;

                case 8:

                    System.out.println("Digite a senha do gerente: ");
                    String senha = scanner.nextLine();

                    if (gerente.autenticar(senha)){
                        System.out.println("Acesso autorizado!");
                    }else{
                        System.out.println("Acesso negado!");
                    }
                    break;

                case 0:

                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida");
            }
        }
        scanner.close();
    }
}