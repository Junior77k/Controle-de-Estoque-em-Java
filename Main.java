package Estoque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Produto: ");
        String nome = sc.next();
        System.out.println("Preco: ");
        double preco = sc.nextDouble();
        System.out.println("Quantidade: ");
        int quantidade = sc.nextInt();

        Produto estoque = new Produto(nome, preco, quantidade);
        

        int opcao = 0;

        while(opcao != 6) {
            System.out.println("=======================");
            System.out.println("1) Consultar dados do produto: ");
            System.out.println("2) Adicionar estoque: ");
            System.out.println("3) Vender item: ");
            System.out.println("4) Consultar valor total estoque: ");
            System.out.println("5) Verificar estoque: ");
            System.out.println("6) Sair: ");
            System.out.println("=======================");
            opcao = sc.nextInt();

            if (opcao == 1){
                System.out.println("Produto:"+ estoque.name());
                System.out.println("Preço:" + estoque.preco());
                System.out.println("Quantidade:" + estoque.quanty());
            }

            else if (opcao == 2) {
                System.out.println("Quantidade que vai pro estoque: " + estoque.quanty());
                quantidade = sc.nextInt();
                estoque.adicionarEstoque(quantidade);
                System.out.println("Estoque atual: " + estoque.quanty());
            }

            else if(opcao == 3) {
                System.out.println("Quantos que voce quer vender: ");
                int vender = sc.nextInt();
                if (estoque.vender(vender)) {
                    
                    System.out.println("Venda feita " + estoque.valorVenda(vender));
                } else{
                    System.out.println("Estoque insuficiente");
                }
                
            }

            else if (opcao == 4) {
                System.out.println("Total do estoque: "+ estoque.valorTotal());
                
            }

            else if (opcao == 5) {
                System.out.println("Verificar estoque: ");
                if (estoque.estoqueBaixo()) {
                    System.out.println("Estoque baixo.");
                } else {
                    System.out.println("Estoque normal.");                    
                }
            }
            else if (opcao == 6) {
                System.out.println("Encerrando......");
            }
            else {
                System.out.println("Opcao invalida.");
            }
    
        }


    sc.close();
        
    }
}
