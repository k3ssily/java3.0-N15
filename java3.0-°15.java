public class Produto {

    private String nome;
    private double preco;

 
    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }


    public void aumentarPreco(double valor) {
        if (valor > 0) {
            this.preco += valor;
        } else {
            System.out.println("O valor deve ser positivo!");
        }
    }

    
    public double getPreco() {
        return this.preco;
    }

   
    public String getNome() {
        return nome;
    }

    
    public void setNome(String nome) {
        this.nome = nome;
    }
}