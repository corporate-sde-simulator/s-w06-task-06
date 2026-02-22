/**
 * Compliance Report — generates audit reports for regulatory review.
 *
 * Author: Meera Sharma (Compliance team)
 * Last Modified: 2026-03-12
 */

import java.util.*;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class ComplianceReport {
    private AuditLogger logger;

    public ComplianceReport(AuditLogger logger) {
        this.logger = logger;
    }

    public Map<String, Object> generateDaily() {
        Map<String, Object> report = new LinkedHashMap<>();
        report.put("reportType", "daily_audit");
        report.put("generatedAt", Instant.now().toString());
        report.put("totalEvents", logger.getTotalEntries());
        report.put("eventBreakdown", logger.getEventCounts());

        List<Map<String, Object>> entries = logger.getEntries();
        Set<String> uniqueUsers = new HashSet<>();
        Set<String> uniqueResources = new HashSet<>();

        for (Map<String, Object> entry : entries) {
            uniqueUsers.add((String) entry.get("userId"));
            uniqueResources.add((String) entry.get("resource"));
        }

        report.put("uniqueUsers", uniqueUsers.size());
        report.put("uniqueResources", uniqueResources.size());

        return report;
    }

    public List<Map<String, Object>> getHighRiskEvents() {
        List<String> highRiskTypes = Arrays.asList(
            "DATA_DELETE", "PERMISSION_CHANGE", "CONFIG_CHANGE", "EXPORT"
        );

        List<Map<String, Object>> highRisk = new ArrayList<>();
        for (Map<String, Object> entry : logger.getEntries()) {
            if (highRiskTypes.contains(entry.get("eventType"))) {
                highRisk.add(entry);
            }
        }
        return highRisk;
    }
}
