import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int option = 1;
        int cost;
        var read = new Scanner(System.in);

        System.out.println("Digite o limite do cartão de crédito: ");
        int balance = read.nextInt();
        List<Product> shoppingList = new ArrayList<>();

        while (balance > 0 && option != 0) {

            System.out.println("Digite o nome do produto: ");
            var product = new Product();
            product.setName(read.next());

            System.out.println("Digite o valor da compra: ");
            cost = read.nextInt();
            if(balance >= cost)
            {
                product.setPrice(cost);
                shoppingList.add(product);
                System.out.println("Compra realizada!");
                balance -= cost;
                shoppingList.sort(Comparator.comparing(Product::getPrice));
                System.out.println("Digite 0 para sair ou 1 para continuar");
                option = read.nextInt();
            } else {
                System.out.println("Saldo insuficiente!");
                option = 0;
            }
        }

        System.out.println("Compras realizadas:\n");
        for (Product product : shoppingList) {
            System.out.println(product);
        }
        System.out.println("\nSaldo do cartão: " + balance);
    }
}