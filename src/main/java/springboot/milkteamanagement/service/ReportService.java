package springboot.milkteamanagement.service;

import springboot.milkteamanagement.model.dto.response.RevenueResponse;

import java.util.List;

public interface ReportService {
    List<RevenueResponse> getRevenueReport(String type);
}
