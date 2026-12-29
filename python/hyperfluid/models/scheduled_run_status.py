# this file is @generated
import typing as t

from ..serialization import StrEnum


class ScheduledRunStatus(StrEnum):
    """Outcome of a saved query's most recent scheduled run."""

    SUCCEEDED = "succeeded"
    FAILED = "failed"


ScheduledRunStatusLiteral: t.TypeAlias = t.Literal["succeeded", "failed"]
"""The values of :class:`ScheduledRunStatus`, which arguments take as plain strings too."""
