package pl.vistula.crud.customer;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class SampleDataLoader implements CommandLineRunner {

    private final CustomerRepository repository;

    public SampleDataLoader(CustomerRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {
            repository.save(new Customer("John", "Smith", "john.smith@example.com"));
            repository.save(new Customer("Anna", "Kowalska", "anna.kowalska@example.com"));
            repository.save(new Customer("Johnny", "Walker", "johnny.walker@example.com"));
        }
    }
}
