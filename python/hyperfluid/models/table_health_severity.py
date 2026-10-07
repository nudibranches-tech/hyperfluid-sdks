# this file is @generated
import typing as t

from ..serialization import StrEnum


class TableHealthSeverity(StrEnum):
    """How much a table's layout is costing, worst finding first.

    `Unknown` is not a middle ground and not a failure — it is the honest answer
    for a table whose metadata could not be read. It must never be collapsed
    into `Healthy`: "we could not measure this" and "this is fine" are different
    claims, and only one of them is safe to act on."""

    UNKNOWN = "unknown"
    HEALTHY = "healthy"
    WARNING = "warning"
    CRITICAL = "critical"


TableHealthSeverityLiteral: t.TypeAlias = t.Literal[
    "unknown", "healthy", "warning", "critical"
]
"""The values of :class:`TableHealthSeverity`, which arguments take as plain strings too."""
