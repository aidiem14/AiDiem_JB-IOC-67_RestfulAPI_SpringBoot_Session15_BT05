package springboot.milkteamanagement.service.impl;

import org.springframework.stereotype.Service;
import springboot.milkteamanagement.model.dto.response.RevenueResponse;
import springboot.milkteamanagement.model.entity.Order;
import springboot.milkteamanagement.repository.OrderRepository;
import springboot.milkteamanagement.service.ReportService;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ReportServiceImpl implements ReportService {
    private final OrderRepository orderRepository;

    public ReportServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public List<RevenueResponse> getRevenueReport(String type) {
        List<Order> orders = orderRepository.findAll();

        final DateTimeFormatter formatter = switch (type.toLowerCase()) {
            case "day" -> DateTimeFormatter.ofPattern("yyyy-MM-dd");
            case "year" -> DateTimeFormatter.ofPattern("yyyy");
            default -> DateTimeFormatter.ofPattern("yyyy-MM");
        };

        Map<String, BigDecimal> groupedRevenue = orders.stream()
                .collect(Collectors.groupingBy(
                        order -> order.getCreatedDate().format(formatter),
                        Collectors.mapping(Order::getTotalMoney, Collectors.reducing(BigDecimal.ZERO, BigDecimal::add))
                ));

        return groupedRevenue.entrySet().stream()
                .map(entry -> RevenueResponse.builder()
                        .period(entry.getKey())
                        .totalRevenue(entry.getValue())
                        .build())
                .collect(Collectors.toList());
    }
}
