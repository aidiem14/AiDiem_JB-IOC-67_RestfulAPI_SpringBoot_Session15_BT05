package springboot.milkteamanagement.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import springboot.milkteamanagement.model.dto.response.RevenueResponse;
import springboot.milkteamanagement.service.ReportService;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/revenue")
    public List<RevenueResponse> getRevenue(@RequestParam(defaultValue = "month") String type) {
        return reportService.getRevenueReport(type);
    }
}
