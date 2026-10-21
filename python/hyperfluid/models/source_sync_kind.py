# this file is @generated
import typing as t

from ..serialization import StrEnum


class SourceSyncKind(StrEnum):
    """What happened to a Git source. Only events are recorded, never every check."""

    APPLIED = "applied"
    NO_CHANGE = "no_change"
    FAILED = "failed"
    RECOVERED = "recovered"
    WARNING = "warning"
    AVAILABLE = "available"
    ATTACHED = "attached"
    EDITED = "edited"
    DETACHED = "detached"


SourceSyncKindLiteral: t.TypeAlias = t.Literal[
    "applied",
    "no_change",
    "failed",
    "recovered",
    "warning",
    "available",
    "attached",
    "edited",
    "detached",
]
"""The values of :class:`SourceSyncKind`, which arguments take as plain strings too."""
