# this file is @generated
import typing as t

from ..serialization import StrEnum


class TableHealthSeverity(StrEnum):
    """How much a table's layout is costing, worst finding first."""

    UNKNOWN = "unknown"
    HEALTHY = "healthy"
    WARNING = "warning"
    CRITICAL = "critical"


TableHealthSeverityLiteral: t.TypeAlias = t.Literal[
    "unknown", "healthy", "warning", "critical"
]
"""The values of :class:`TableHealthSeverity`, which arguments take as plain strings too."""
