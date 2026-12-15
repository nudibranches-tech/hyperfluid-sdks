# this file is @generated
import typing as t

from ..serialization import StrEnum


class ReleaseStatus(StrEnum):
    """The values of `ReleaseStatus`; others are kept as received."""

    RUNNING = "running"
    FAILED = "failed"
    RELEASED = "released"


ReleaseStatusLiteral: t.TypeAlias = t.Literal["running", "failed", "released"]
"""The values of :class:`ReleaseStatus`, which arguments take as plain strings too."""
