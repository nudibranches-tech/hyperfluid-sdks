# this file is @generated
import typing as t

from ..serialization import StrEnum


class CodeTitleSourceDto(StrEnum):
    """Where a session's title comes from."""

    AUTO = "auto"
    AGENT = "agent"
    USER = "user"


CodeTitleSourceDtoLiteral: t.TypeAlias = t.Literal["auto", "agent", "user"]
"""The values of :class:`CodeTitleSourceDto`, which arguments take as plain strings too."""
