# this file is @generated
import typing as t

from ..serialization import StrEnum


class ResourceMode(StrEnum):
    """Governs what happens with the CPU rightsizing recommendation
    computed for this app every 6h from its measured p95 CPU usage."""

    MANUAL = "manual"
    ADVISORY = "advisory"
    MANAGED = "managed"


ResourceModeLiteral: t.TypeAlias = t.Literal["manual", "advisory", "managed"]
"""The values of :class:`ResourceMode`, which arguments take as plain strings too."""
