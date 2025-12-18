package PaymentGateway;

public interface OrderService {
	void processOrder(Order order);

	void getAllOrders();
}
