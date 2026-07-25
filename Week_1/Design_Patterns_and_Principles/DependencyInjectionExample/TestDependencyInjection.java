package DependencyInjectionExample;

public class TestDependencyInjection {
    public static void main(String[] args) {
        CustomerRepository repository = new CustomerRepositoryImpl();
        CustomerService service = new CustomerService(repository);
        
        service.displayCustomer("1001");
    }
}
