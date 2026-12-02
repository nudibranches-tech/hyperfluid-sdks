# this file is @generated
import typing as t

from ..serialization import StrEnum


class ArgocdHealthStatus(StrEnum):
    """The values of `ArgocdHealthStatus`; others are kept as received."""

    HEALTHY = "healthy"
    PROGRESSING = "progressing"
    DEGRADED = "degraded"
    SUSPENDED = "suspended"
    MISSING = "missing"
    UNKNOWN = "unknown"


ArgocdHealthStatusLiteral: t.TypeAlias = t.Literal[
    "healthy", "progressing", "degraded", "suspended", "missing", "unknown"
]
"""The values of :class:`ArgocdHealthStatus`, which arguments take as plain strings too."""
