# FINSERV-4224: Refactor compliance audit logger

**Status:** In Progress · **Priority:** Medium
**Sprint:** Sprint 28 · **Story Points:** 5
**Reporter:** Meera Sharma (Compliance Lead) · **Assignee:** You (Intern)
**Due:** End of sprint (Friday)
**Labels:** `backend`, `java`, `compliance`, `audit`
**Task Type:** Code Maintenance

---

## Description

The audit logger tracks all user actions for compliance reporting. It works but has code quality issues. Refactor without changing behavior.

## Acceptance Criteria

- [ ] Magic strings for event types extracted to enum constants
- [ ] Duplicate formatting logic consolidated
- [ ] Thread safety issues with shared StringBuilder fixed
- [ ] All tests still pass
