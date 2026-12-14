# this file is @generated
import typing as t

from ..serialization import StrEnum


class UserPoolClientKind(StrEnum):
    """The values of `UserPoolClientKind`; others are kept as received."""

    CONFIDENTIAL = "Confidential"
    PUBLIC = "Public"
    MACHINE = "Machine"


UserPoolClientKindLiteral: t.TypeAlias = t.Literal["Confidential", "Public", "Machine"]
"""The values of :class:`UserPoolClientKind`, which arguments take as plain strings too."""
