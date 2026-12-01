# this file is @generated
import typing as t

from ..serialization import StrEnum


class CodeProfileSharingDto(StrEnum):
    """The values of `CodeProfileSharingDto`; others are kept as received."""

    TEAM = "team"
    PERSONAL = "personal"


CodeProfileSharingDtoLiteral: t.TypeAlias = t.Literal["team", "personal"]
"""The values of :class:`CodeProfileSharingDto`, which arguments take as plain strings too."""
