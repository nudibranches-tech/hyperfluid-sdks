# this file is @generated
import typing as t

from ..serialization import StrEnum


class CodeCommandKind(StrEnum):
    """The values of `CodeCommandKind`; others are kept as received."""

    COMMAND = "command"
    SKILL = "skill"


CodeCommandKindLiteral: t.TypeAlias = t.Literal["command", "skill"]
"""The values of :class:`CodeCommandKind`, which arguments take as plain strings too."""
