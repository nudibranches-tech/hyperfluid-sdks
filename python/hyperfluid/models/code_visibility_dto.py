# this file is @generated
import typing as t

from ..serialization import StrEnum


class CodeVisibilityDto(StrEnum):
    """The values of `CodeVisibilityDto`; others are kept as received."""

    PRIVATE = "private"
    TEAM_VIEW = "team_view"


CodeVisibilityDtoLiteral: t.TypeAlias = t.Literal["private", "team_view"]
"""The values of :class:`CodeVisibilityDto`, which arguments take as plain strings too."""
