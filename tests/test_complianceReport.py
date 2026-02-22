"""Tests for Compliance report generator."""
import pytest, sys, os
sys.path.insert(0, os.path.join(os.path.dirname(__file__), "..", "src"))
from complianceReport import ComplianceReport
from ruleChecker import RuleChecker

class TestMain:
    def test_basic(self):
        obj = ComplianceReport()
        assert obj.process({"key": "val"}) is not None
    def test_empty(self):
        obj = ComplianceReport()
        assert obj.process(None) is None
    def test_stats(self):
        obj = ComplianceReport()
        obj.process({"x": 1})
        assert obj.get_stats()["processed"] == 1

class TestSupport:
    def test_basic(self):
        obj = RuleChecker()
        assert obj.process({"key": "val"}) is not None

if __name__ == "__main__":
    pytest.main([__file__, "-v"])
