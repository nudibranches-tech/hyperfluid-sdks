# this file is @generated
import typing as t

from ..serialization import StrEnum


class CodePermissionModeDto(StrEnum):
    """What the agent does without asking the owner."""

    AUTO = "auto"
    ASK = "ask"


CodePermissionModeDtoLiteral: t.TypeAlias = t.Literal["auto", "ask"]
"""The values of :class:`CodePermissionModeDto`, which arguments take as plain strings too."""
