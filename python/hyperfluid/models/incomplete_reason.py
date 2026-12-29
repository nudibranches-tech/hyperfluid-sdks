# this file is @generated
import typing as t

from ..serialization import StrEnum


class IncompleteReason(StrEnum):
    """The values of `IncompleteReason`; others are kept as received."""

    OUTDATED = "outdated"
    LAST_SCAN_FAILED = "last_scan_failed"
    TRUNCATED = "truncated"


IncompleteReasonLiteral: t.TypeAlias = t.Literal[
    "outdated", "last_scan_failed", "truncated"
]
"""The values of :class:`IncompleteReason`, which arguments take as plain strings too."""
