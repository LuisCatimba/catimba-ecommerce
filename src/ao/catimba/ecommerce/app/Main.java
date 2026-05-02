package ao.catimba.ecommerce.app;

import ao.catimba.ecommerce.model.*;
import ao.catimba.ecommerce.repository.*;
import ao.catimba.ecommerce.service.*;
import ao.catimba.ecommerce.utils.SetupDatabase;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        GenericRepository<Customer> custRepo = new GenericRepository<>("db/customers.dat");
        GenericRepository<Product> prodRepo = new GenericRepository<>("db/products.dat");
        GenericRepository<Order> orderRepo = new GenericRepository<>("db/orders.dat");

        ShipmentService shipmentService = new ShipmentService(orderRepo);
        OrderService orderService = new OrderService(custRepo, orderRepo, prodRepo, shipmentService);

         SetupDatabase setup = new SetupDatabase(custRepo, prodRepo);
         setup.addClientes();
         setup.addProducts();

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n========= MENU CATIMBA E-COMMERCE =========");
            System.out.println("1. Ver Vitrine de Produtos");
            System.out.println("2. Fazer Novo Pedido");
            System.out.println("3. Ver Fila de Logística (Shipment)");
            System.out.println("4. Processar Próxima Entrega");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (opcao) {
                    case 1:
                        exibirVitrine(prodRepo);
                        break;

                    case 2:
                        System.out.print("Digite o seu documento (ex: 008090302KS040): ");
                        String clienteId = scanner.nextLine().trim();

                        List<String> itensEscolhidos = new ArrayList<>();
                        String input = "";
                        while (true) {
                            System.out.println("ID do produto (ou 'N' para finalizar)");
                            input = scanner.nextLine().trim();
                            if(input.equalsIgnoreCase("n")){
                                break;
                            }
                            itensEscolhidos.add(input);
                        }

                        orderService.placeOrder(clienteId, itensEscolhidos);
                        System.out.println("Pedido realizado com sucesso!");
                        break;

                    case 3:
                        System.out.println("Pedidos em espera: " + shipmentService.pendingOrders());
                        break;

                    case 4:
                        shipmentService.processNext();
                        break;

                    case 0:
                        System.out.println("Saindo...");
                        return;

                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (Exception e) {
                System.err.println("ERRO: " + e.getMessage());
            }
        }
    }

    private static void exibirVitrine(GenericRepository<Product> prodRepo) {
        System.out.println("                         VITRINE DE PRODUTOS CATIMBA");

        System.out.printf("%-20s | %-40s | %-30s\n", "ID DO PRODUTO", "NOME DO ITEM", "PREÇO (AKZ)");

        prodRepo.findAll().values().forEach(p -> {
            System.out.printf("%-20s | %-40s | %,30.2f AKZ\n",
                    p.getId(),
                    p.getName(),
                    p.getPrice());
        });

        System.out.println("-".repeat(95));
    }
}