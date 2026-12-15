# this file is @generated
import typing as t

from ..serialization import StrEnum


class PreviewPower(StrEnum):
    """Where a Preview stands for the person looking at it."""

    STARTING = "starting"
    RUNNING = "running"
    DEGRADED = "degraded"
    ASLEEP = "asleep"
    STOPPED = "stopped"
    FAILED = "failed"
    REMOVED = "removed"
    UNKNOWN = "unknown"


PreviewPowerLiteral: t.TypeAlias = t.Literal[
    "starting",
    "running",
    "degraded",
    "asleep",
    "stopped",
    "failed",
    "removed",
    "unknown",
]
"""The values of :class:`PreviewPower`, which arguments take as plain strings too."""
