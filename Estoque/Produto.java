package Estoque;

public class Produto {
    private String nome;
    private double preco;
    private int quanty;

    public Produto(String nome, double preco, int quanty){
        this.nome = nome;
        this.preco = preco;
        this.quanty = quanty;
    }

    public String name(){
        return nome;
    }

    public double preco(){
        return preco;
    }
    public int quanty(){
        return quanty;
    }

    public void adicionarEstoque(int adicionar){
        if (adicionar > 0) {
            quanty += adicionar;
        } else {
            System.out.println("O estoque nao pode ser menor que 0");
        }
    }
    public boolean vender(int vendo){
        if (vendo <= quanty && vendo > 0) {
            quanty -= vendo;
            return true;
        } else {
            return false;
        }
    }
    public double valorVenda(int unidades){
        double total = preco * unidades;
        if (unidades >= 10){
            total = total - (total * 0.10);
        }
        return total;
    }
    public double valorTotal(){
        return preco * quanty;
    }

    public boolean estoqueBaixo(){
        return quanty <= 5;
    }
    

}
