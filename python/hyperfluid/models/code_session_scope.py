# this file is @generated
import typing as t

from ..serialization import StrEnum


class CodeSessionScope(StrEnum):
    """The values of `CodeSessionScope`; others are kept as received."""

    MINE = "mine"
    SHARED = "shared"
    ALL = "all"


CodeSessionScopeLiteral: t.TypeAlias = t.Literal["mine", "shared", "all"]
"""The values of :class:`CodeSessionScope`, which arguments take as plain strings too."""
