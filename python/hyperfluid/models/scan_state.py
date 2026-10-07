# this file is @generated
import typing as t

from ..serialization import StrEnum


class ScanState(StrEnum):
    """The lifecycle of a scanned digest as the UI should read it — derived, not
    stored (see [`crate::hf_console::domain::workload_security::risk::scan_state`])."""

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
