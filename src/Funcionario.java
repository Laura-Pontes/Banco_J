class Funcionario implements Autenticavel {

    protected String nome;
    protected String senha;

    public void Funcionarios(String nome, String senha){
        this.nome = nome;
        this.senha = senha;
    }
    @Override
    public boolean autenticar(String senha){
        return this.senha.equals(senha);
    }
}
