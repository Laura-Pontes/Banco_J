import java.util.ArrayList;

public class banco {
    ArrayList<Conta> contas = new ArrayList<>();

    public void criarConta(Conta conta){
        contas.add(conta);
    }
    public void listarContas(){

        if (contas.isEmpty()){
            System.out.println("Nenhuma conta foi Adicionada!");
            return;
        }

        for(int i = 0 ; i <contas.size(); i++){
            System.out.println("Conta " + i);
            contas.get(i).exibirDados();
            System.out.println("----------------");
        }
    }

    public Conta buscarConta(int indice){

        if(indice >= 0 && indice < contas.size()){
            return contas.get(indice);
        }
        return null;
    }
}
