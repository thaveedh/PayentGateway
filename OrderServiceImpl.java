package PaymentGateway;

	public class OrderServiceImpl implements OrderService{

		public void processOrder(Order order) {
			saveOrder(order);
			generateInvoice(order);
			sendMail(order);
			sendSMS(order);
		}
		
		public void getAllOrders() {
			System.out.println("All orders checked out...");
		}

		private void sendSMS(Order order) {
			System.out.println("Message sent.....");

		}

		private void sendMail(Order order) {
			System.out.println("Email sent.....");

		}

		private void generateInvoice(Order order) {
			System.out.println("invoice generated.....");

		}

		private void saveOrder(Order order) {
			System.out.println("Order saved to database and inserted successfully...");

		}
}
