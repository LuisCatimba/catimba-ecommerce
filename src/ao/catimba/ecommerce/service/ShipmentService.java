package ao.catimba.ecommerce.service;

import ao.catimba.ecommerce.exceptions.QueueIsEmptyExceptions;
import ao.catimba.ecommerce.model.Order;
import ao.catimba.ecommerce.repository.GenericRepository;

import java.util.LinkedList;
import java.util.Queue;

public class ShipmentService {
    private Queue<Order> orderQueue = new LinkedList<>();
    private GenericRepository<Order> orderRepo;

    public ShipmentService(GenericRepository<Order> orderRepo){
        this.orderRepo = orderRepo;
        this.orderQueue.addAll(orderRepo.findAll().values());
    }

    public void addInFile (Order order){
        orderQueue.add(order);
    }

    public void processNext()
    throws QueueIsEmptyExceptions{
        Order order = orderQueue.poll();

        if(order == null){
            throw new QueueIsEmptyExceptions("Não existem pedidos para processar!");
        }

        System.out.println("ENVIANDO AGORA: Pedido de " + order.getCustomer().getFullName());
        System.out.println("Itens: " + order.getProducts().size() + " produtos prontos para despacho.");

        orderRepo.delete(order.getId());
    }

    public int pendingOrders(){
        return this.orderQueue.size();
    }
}
