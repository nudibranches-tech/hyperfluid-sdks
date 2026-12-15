# this file is @generated
import typing as t

from ..serialization import StrEnum


class ChangeStatus(StrEnum):
    """Where a Change stands (ADR-0060 D13.2). The UI words are Draft, In review, Applied, Closed."""

    DRAFT = "draft"
    OPEN = "open"
    MERGED = "merged"
    CLOSED = "closed"


ChangeStatusLiteral: t.TypeAlias = t.Literal["draft", "open", "merged", "closed"]
"""The values of :class:`ChangeStatus`, which arguments take as plain strings too."""
