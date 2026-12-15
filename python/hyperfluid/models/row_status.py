# this file is @generated
import typing as t

from ..serialization import StrEnum


class RowStatus(StrEnum):
    """The values of `RowStatus`; others are kept as received."""

    PROPOSED = "proposed"
    KEPT = "kept"
    DROPPED = "dropped"


RowStatusLiteral: t.TypeAlias = t.Literal["proposed", "kept", "dropped"]
"""The values of :class:`RowStatus`, which arguments take as plain strings too."""
