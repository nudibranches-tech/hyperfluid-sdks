# this file is @generated
import typing as t

from ..serialization import StrEnum


class BuildStatus(StrEnum):
    """The values of `BuildStatus`; others are kept as received."""

    QUEUED = "queued"
    WAITING = "waiting"
    RUNNING = "running"
    SUCCEEDED = "succeeded"
    FAILED = "failed"


BuildStatusLiteral: t.TypeAlias = t.Literal[
    "queued", "waiting", "running", "succeeded", "failed"
]
"""The values of :class:`BuildStatus`, which arguments take as plain strings too."""
