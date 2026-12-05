package pl.vistula.crud.customer;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerStatisticsController {

    private static final String CONTRIBUTOR_STUDENT_ID = "79730";

    private final CustomerService service;

    public CustomerStatisticsController(CustomerService service) {
        this.service = service;
    }

    @GetMapping("/api/customers/statistics")
    public Map<String, Object> statistics() {
        return Map.of(
                "totalCustomers", service.count(),
                "contributorStudentId", CONTRIBUTOR_STUDENT_ID);
    }
}
