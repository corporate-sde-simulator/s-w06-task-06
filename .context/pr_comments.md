# PR Review - Compliance report generator (by Vikram Singh)

## Reviewer: Pooja Reddy
---

**Overall:** Good foundation but critical bugs need fixing before merge.

### `complianceReport.py`

> **Bug #1:** Date range for quarterly report uses calendar quarter but calculates fiscal quarter boundaries wrong
> This is the higher priority fix. Check the logic carefully and compare against the design doc.

### `ruleChecker.py`

> **Bug #2:** Summary percentage rounds down at every step and cumulative rounding error makes totals not add to 100
> This is more subtle but will cause issues in production. Make sure to add a test case for this.

---

**Vikram Singh**
> Acknowledged. I have documented the issues for whoever picks this up.
