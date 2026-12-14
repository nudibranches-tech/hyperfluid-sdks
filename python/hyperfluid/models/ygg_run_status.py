# this file is @generated
import typing as t

from ..serialization import StrEnum


class YggRunStatus(StrEnum):
    """The values of `YggRunStatus`; others are kept as received."""

    QUEUED = "queued"
    STARTING = "starting"
    RUNNING = "running"
    SUCCEEDED = "succeeded"
    FAILED = "failed"
    CANCELLED = "cancelled"
    TAKEN_OVER = "taken_over"


YggRunStatusLiteral: t.TypeAlias = t.Literal[
    "queued", "starting", "running", "succeeded", "failed", "cancelled", "taken_over"
]
"""The values of :class:`YggRunStatus`, which arguments take as plain strings too."""
