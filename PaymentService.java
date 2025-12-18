package PaymentGateway;

public interface PaymentService {
	void savePayment(Payment payment); 
}

class PaymentServiceImpl implements PaymentService {

	@Override
	public void savePayment(Payment payment) {
		System.out.println("All payment details were saved....");
	}
	
}
