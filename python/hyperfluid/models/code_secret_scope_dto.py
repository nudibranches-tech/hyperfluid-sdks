# this file is @generated
import typing as t

from ..serialization import StrEnum


class CodeSecretScopeDto(StrEnum):
    """The values of `CodeSecretScopeDto`; others are kept as received."""

    ORGANIZATION = "organization"
    OWNER = "owner"
    CONSOLE = "console"


CodeSecretScopeDtoLiteral: t.TypeAlias = t.Literal["organization", "owner", "console"]
"""The values of :class:`CodeSecretScopeDto`, which arguments take as plain strings too."""
