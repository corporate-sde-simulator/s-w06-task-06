/**
 * Audit Logger — records all user actions for SOX/PCI compliance.
 *
 * Immutable audit trail of who did what, when, and from where.
 *
 * Author: Meera Sharma (Compliance team)
 * Last Modified: 2026-03-12
 */

import java.util.*;
import java.time.Instant;

public class AuditLogger {
    private List<Map<String, Object>> entries;
    private StringBuilder buffer;

    public AuditLogger() {
        this.entries = new ArrayList<>();
        this.buffer = new StringBuilder();
    }

    // Extract these to an enum AuditEventType with values:
    // LOGIN, LOGOUT, DATA_ACCESS, DATA_MODIFY, DATA_DELETE, PERMISSION_CHANGE,
    // CONFIG_CHANGE, EXPORT, API_CALL
    public void log(String userId, String eventType, String resource,
                    String details, String ipAddress) {
        Map<String, Object> entry = new LinkedHashMap<>();
        entry.put("timestamp", Instant.now().toString());
        entry.put("userId", userId);
        entry.put("eventType", eventType);
        entry.put("resource", resource);
        entry.put("details", details);
        entry.put("ipAddress", ipAddress);
        entry.put("id", UUID.randomUUID().toString());

        entries.add(entry);

        // in formatEntry() below. Extract to a single method and reuse.
        buffer.append(String.format("[%s] %s | %s | %s | %s | %s\n",
            entry.get("timestamp"), userId, eventType, resource, details, ipAddress));
    }

    // Consolidate into one method like formatEntry(Map<String, Object>).
    public String formatEntry(Map<String, Object> entry) {
        return String.format("[%s] %s | %s | %s | %s | %s",
            entry.get("timestamp"),
            entry.get("userId"),
            entry.get("eventType"),
            entry.get("resource"),
            entry.get("details"),
            entry.get("ipAddress"));
    }

    public List<Map<String, Object>> getEntries() {
        return Collections.unmodifiableList(entries);
    }

    public List<Map<String, Object>> getByUser(String userId) {
        List<Map<String, Object>> result = new ArrayList<>();
        for (Map<String, Object> entry : entries) {
            if (userId.equals(entry.get("userId"))) {
                result.add(entry);
            }
        }
        return result;
    }

    public List<Map<String, Object>> getByEventType(String eventType) {
        List<Map<String, Object>> result = new ArrayList<>();
        for (Map<String, Object> entry : entries) {
            if (eventType.equals(entry.get("eventType"))) {
                result.add(entry);
            }
        }
        return result;
    }

    // The shared StringBuilder buffer could be corrupted if multiple threads
    // call log() concurrently. Either synchronize access or use a
    // thread-safe alternative like StringBuffer or ConcurrentLinkedQueue<String>.
    public String getBufferedLogs() {
        return buffer.toString();
    }

    public Map<String, Integer> getEventCounts() {
        Map<String, Integer> counts = new HashMap<>();
        for (Map<String, Object> entry : entries) {
            String type = (String) entry.get("eventType");
            counts.merge(type, 1, Integer::sum);
        }
        return counts;
    }

    public int getTotalEntries() {
        return entries.size();
    }
}
