import java.util.ArrayList;

public class Pedido {

  
    class ItemPedido {
        String nome;
        int quantidade;
        double precoUnitario;

        public ItemPedido(String nome, int quantidade, double precoUnitario) {
            this.nome = nome;
            this.quantidade = quantidade;
            this.precoUnitario = precoUnitario;
        }


        double getSubtotal() {
            return quantidade * precoUnitario;
        }
    }

  
    private ArrayList<ItemPedido> itens = new ArrayList<>();

    public void adicionarItem(String nome, int quantidade, double preco) {
        ItemPedido item = new ItemPedido(nome, quantidade, preco);
        itens.add(item);
    }

    public double valorTotal() {
        double total = 0;
        for (ItemPedido item : itens) {
            total += item.getSubtotal();
        }
        return total;
    }
}



//Main(Main.java)

public class Main {
    public static void main(String[] args) {

        Pedido pedido = new Pedido();

        pedido.adicionarItem("Teclado", 2, 150.0);
        pedido.adicionarItem("Mouse", 1, 80.0);

        System.out.println("Valor total do pedido: R$ " + pedido.valorTotal());
    }
}


