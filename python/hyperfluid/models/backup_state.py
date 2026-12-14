# this file is @generated
import typing as t

from ..serialization import StrEnum


class BackupState(StrEnum):
    """Where a final backup stands."""

    NOT_STARTED = "not_started"
    RUNNING = "running"
    COMPLETED = "completed"
    FAILED = "failed"


BackupStateLiteral: t.TypeAlias = t.Literal[
    "not_started", "running", "completed", "failed"
]
"""The values of :class:`BackupState`, which arguments take as plain strings too."""
