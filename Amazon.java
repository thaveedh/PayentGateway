package PaymentGateway;

import java.util.LinkedList;

public class Amazon {
	public static void main(String[] args) {

		// USER create
		Users user = new Users();
		user.setId(1);
		user.setName("Ravi");

		// ADDRESSES create
		Address a1 = new Address();
		a1.setId(101);
		a1.setUserId(1);
		a1.setAddress("Chennai");

		Address a2 = new Address();
		a2.setId(102);
		a2.setUserId(1);
		a2.setAddress("Bangalore");

		LinkedList<Address> list = new LinkedList<>();
		list.add(a1);
		list.add(a2);
		user.setAddresses(list);

		// ADDRESS SELECT (say user picks Chennai)
		Address selected = user.getAddresses().get(0);

		// ORDER create
		Order order = new Order();
		order.setId("ORD101");
		order.setUserId(user.getId());
		order.setProductId(501);
		order.setAddressId(selected.getId());

		// PROCESS ORDER
		OrderService orderService = new OrderServiceImpl();
		orderService.processOrder(order);
		orderService.getAllOrders();

		// PAYMENT
		Payment payment = new Payment();
		payment.setOrderId(order.getId());
		payment.setUserId(user.getId());
		payment.setAmount(500.0f);
		payment.setPaymentMode(1);

		PaymentService paymentService = new PaymentServiceImpl();
		paymentService.savePayment(payment);
		payment.success();
	}
}
