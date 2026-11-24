# this file is @generated
import typing as t

from ..serialization import StrEnum


class CoverageStatus(StrEnum):
    """The values of `CoverageStatus`; others are kept as received."""

    PLANNED = "planned"
    NOT_APPLICABLE = "not_applicable"
    OUT_OF_SCOPE = "out_of_scope"
    IN_PROGRESS = "in_progress"
    COVERED = "covered"
    CANDIDATE = "candidate"
    BLOCKED = "blocked"
    DEFERRED = "deferred"


CoverageStatusLiteral: t.TypeAlias = t.Literal[
    "planned",
    "not_applicable",
    "out_of_scope",
    "in_progress",
    "covered",
    "candidate",
    "blocked",
    "deferred",
]
"""The values of :class:`CoverageStatus`, which arguments take as plain strings too."""
