package org.example.backendsampahtraker.controller;

import org.example.backendsampahtraker.entity.Report;
import org.example.backendsampahtraker.repository.ReportRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportRepository reportRepository;

    public ReportController(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    @GetMapping
    public List<Report> getAllReports() {
        return reportRepository.findAll();
    }

    @PostMapping
    public Report createReport(@RequestBody Report report) {
        return reportRepository.save(report);
    }

    @GetMapping("/{id}")
    public Report getReportById(@PathVariable Long id) {
        return reportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Report tidak ditemukan"));
    }

    @PutMapping("/{id}")
    public Report updateReport(@PathVariable Long id,
                               @RequestBody Report updatedReport) {

        Report report = reportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Report tidak ditemukan"));

        report.setTitle(updatedReport.getTitle());
        report.setDescription(updatedReport.getDescription());
        report.setLatitude(updatedReport.getLatitude());
        report.setLongitude(updatedReport.getLongitude());
        report.setStatus(updatedReport.getStatus());

        return reportRepository.save(report);
    }

    @DeleteMapping("/{id}")
    public String deleteReport(@PathVariable Long id) {

        Report report = reportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Report tidak ditemukan"));

        reportRepository.delete(report);

        return "Report berhasil dihapus";
    }
}