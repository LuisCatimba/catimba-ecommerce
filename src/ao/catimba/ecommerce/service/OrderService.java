package ao.catimba.ecommerce.service;

import ao.catimba.ecommerce.exceptions.EntidadeNaoEncontrada;
import ao.catimba.ecommerce.model.Customer;
import ao.catimba.ecommerce.model.Order;
import ao.catimba.ecommerce.model.Product;
import ao.catimba.ecommerce.repository.GenericRepository;

import java.util.ArrayList;
import java.util.List;

public class OrderService {
    private GenericRepository<Customer> customerRepo;
    private GenericRepository<Order> orderRepo;
    private GenericRepository<Product> productRepo;
    private ShipmentService shipmentService;

    public OrderService(GenericRepository<Customer> customerRepo,
                        GenericRepository<Order> orderRepo,
                        GenericRepository<Product> productRepo,
                        ShipmentService shipmentService){
        this.customerRepo = customerRepo;
        this.orderRepo = orderRepo;
        this.productRepo = productRepo;
        this.shipmentService = shipmentService;
    }

    public void placeOrder(String id, List<String> productIds) throws EntidadeNaoEncontrada {
        List<Product> products = new ArrayList<>();
        Customer customer = customerRepo.getById(id);
        if(customer == null){
            throw new EntidadeNaoEncontrada("Cliente com id "+id+" não encontrado!");
        }

        for(String productId: productIds){
            Product product = productRepo.getById(productId);
            if (product == null){
                throw new EntidadeNaoEncontrada("Producto com "+productId+" não encontrado");
            }
            products.add(product);
        }

        Order order = new Order(customer);
        order.setProducts(products);

        shipmentService.addInFile(order);
        orderRepo.addEntity(order.getId(), order);
    }
}
