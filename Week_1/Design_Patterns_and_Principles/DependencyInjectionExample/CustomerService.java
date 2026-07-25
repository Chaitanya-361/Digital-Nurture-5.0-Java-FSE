package DependencyInjectionExample;

public class CustomerService {
    private CustomerRepository repository;
    
    // Constructor Injection
    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }
    
    public void displayCustomer(String id) {
        System.out.println(repository.findCustomerById(id));
    }
}
