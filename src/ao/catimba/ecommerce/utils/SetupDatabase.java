package ao.catimba.ecommerce.utils;

import ao.catimba.ecommerce.model.*;
import ao.catimba.ecommerce.repository.GenericRepository;

public class SetupDatabase {

    private GenericRepository<Customer> customerRepository;
    private GenericRepository<Product> productRepository;

    public SetupDatabase(GenericRepository<Customer> customerRepository, GenericRepository<Product> productRepository){
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }

    Customer c1 = new Customer("John Doe", "123456789JD01", "john.doe@example.com", "900000001");
    Customer c2 = new Customer("Jane Smith", "987654321JS02", "jane.smith@example.com", "900000002");
    Customer c3 = new Customer("Alice Johnson", "112233445AJ03", "alice.j@example.com", "900000003");
    Customer c4 = new Customer("Bob Wilson", "556677889BW04", "bob.wilson@example.com", "900000004");
    Customer c5 = new Customer("Charlie Brown", "998877665CB05", "charlie.b@example.com", "900000005");

    Product p1 = new Product("Cerveja Cuca (Grade 24)", 8500.00);
    Product p2 = new Product("Cerveja N'gola (Grade 24)", 8200.00);
    Product p3 = new Product("Sumo Blue (Lata 330ml)", 400.00);
    Product p4 = new Product("Água Pura (Pack 6x1.5L)", 1950.00);
    Product p5 = new Product("Fuba de Milho de Benguela (5kg)", 4800.00);
    Product p6 = new Product("Arroz Tio Lucas (5kg)", 6500.00);
    Product p7 = new Product("Óleo Alimentar Fula (1L)", 1600.00);
    Product p8 = new Product("Leite em Pó Nido (400g)", 6200.00);
    Product p9 = new Product("Café Ginga (250g)", 2400.00);
    Product p10 = new Product("Açúcar Kwanza (1kg)", 1250.00);
    Product p11 = new Product("Massa Alimentar Milaneza (500g)", 750.00);
    Product p12 = new Product("Sardinha em Lata (Nacional)", 900.00);
    Product p13 = new Product("Sal de Benguela (1kg)", 350.00);
    Product p14 = new Product("Chouriço de Quibala (Unidade)", 1500.00);
    Product p15 = new Product("Vinho do Porto (Garrafa)", 4500.00);

    public void addClientes(){

        customerRepository.clear();

        customerRepository.addEntity(c1.getDocument(), c1);
        customerRepository.addEntity(c2.getDocument(), c2);
        customerRepository.addEntity(c3.getDocument(), c3);
        customerRepository.addEntity(c4.getDocument(), c4);
        customerRepository.addEntity(c5.getDocument(), c5);
    }

    public void addProducts(){

        productRepository.clear();

        productRepository.addEntity(p1.getId(), p1);
        productRepository.addEntity(p2.getId(), p2);
        productRepository.addEntity(p3.getId(), p3);
        productRepository.addEntity(p4.getId(), p4);
        productRepository.addEntity(p5.getId(), p5);
        productRepository.addEntity(p6.getId(), p6);
        productRepository.addEntity(p7.getId(), p7);
        productRepository.addEntity(p8.getId(), p8);
        productRepository.addEntity(p9.getId(), p9);
        productRepository.addEntity(p10.getId(), p10);
        productRepository.addEntity(p11.getId(), p11);
        productRepository.addEntity(p12.getId(), p12);
        productRepository.addEntity(p13.getId(), p13);
        productRepository.addEntity(p14.getId(), p14);
        productRepository.addEntity(p15.getId(), p15);
    }
}
