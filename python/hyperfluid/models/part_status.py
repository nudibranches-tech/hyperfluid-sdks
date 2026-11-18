# this file is @generated
import typing as t

from ..serialization import StrEnum


class PartStatus(StrEnum):
    """What one part of a logs answer holds (ADR-0064 §4.1)."""

    OK = "ok"
    SKIPPED = "skipped"
    FAILED = "failed"
    TIMEOUT = "timeout"
    BUSY = "busy"


PartStatusLiteral: t.TypeAlias = t.Literal["ok", "skipped", "failed", "timeout", "busy"]
"""The values of :class:`PartStatus`, which arguments take as plain strings too."""
