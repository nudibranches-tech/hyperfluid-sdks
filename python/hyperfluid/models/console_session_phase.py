# this file is @generated
import typing as t

from ..serialization import StrEnum


class ConsoleSessionPhase(StrEnum):
    """Whether a console session record marks its start or its end."""

    OPENED = "opened"
    CLOSED = "closed"


ConsoleSessionPhaseLiteral: t.TypeAlias = t.Literal["opened", "closed"]
"""The values of :class:`ConsoleSessionPhase`, which arguments take as plain strings too."""
