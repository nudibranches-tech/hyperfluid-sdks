# this file is @generated
import typing as t

from ..serialization import StrEnum


class ScanState(StrEnum):
    """Where the scan of an image stands."""

    NEVER_SCANNED = "never_scanned"
    QUEUED = "queued"
    SCANNING = "scanning"
    FRESH = "fresh"
    STALE = "stale"
    FAILED = "failed"


ScanStateLiteral: t.TypeAlias = t.Literal[
    "never_scanned", "queued", "scanning", "fresh", "stale", "failed"
]
"""The values of :class:`ScanState`, which arguments take as plain strings too."""
