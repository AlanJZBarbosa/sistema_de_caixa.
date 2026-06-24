package org.example;
public class Main {

    public static void main(String[] args) {

        String nomeDoProduto = "Hamburgão";
        int quantidadeVendido = 14;
        double precoUnitario = 8.50;
        double valorTotal = precoUnitario * quantidadeVendido;
        boolean pagamentoRealizado = true;


        System.out.println("Produto comprado: " + nomeDoProduto);

        System.out.println("Quantidade comprada: " + quantidadeVendido);

        System.out.println("Valor do produto: " + precoUnitario);

        System.out.println("Valor total da compra: " + valorTotal);

        System.out.println("Pagamento confirmado/negado: " + pagamentoRealizado);

        if (valorTotal >= 20.00) {

            System.out.println("Brinde surpresa adicionado ao pedido!");
        } else {
            System.out.println("Faltam poucos reais para você ganhar um brinde!");
        }

        System.out.println("Preparando seu pedido: ");
        for (int i = 1; i <= quantidadeVendido; i++) {
            System.out.println("Quantidade pronta: " + i);
        }

    }
}