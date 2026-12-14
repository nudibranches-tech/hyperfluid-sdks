# this file is @generated
import typing as t

from ..serialization import StrEnum


class DecisionStatus(StrEnum):
    """The values of `DecisionStatus`; others are kept as received."""

    PROPOSED = "proposed"
    ACCEPTED = "accepted"
    SUPERSEDED = "superseded"


DecisionStatusLiteral: t.TypeAlias = t.Literal["proposed", "accepted", "superseded"]
"""The values of :class:`DecisionStatus`, which arguments take as plain strings too."""
