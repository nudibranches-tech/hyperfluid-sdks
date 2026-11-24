# this file is @generated
import typing as t

from ..serialization import StrEnum


class AttemptStatus(StrEnum):
    """The values of `AttemptStatus`; others are kept as received."""

    COVERED = "covered"
    CANDIDATE = "candidate"
    BLOCKED = "blocked"


AttemptStatusLiteral: t.TypeAlias = t.Literal["covered", "candidate", "blocked"]
"""The values of :class:`AttemptStatus`, which arguments take as plain strings too."""
