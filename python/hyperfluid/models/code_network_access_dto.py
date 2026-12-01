# this file is @generated
import typing as t

from ..serialization import StrEnum


class CodeNetworkAccessDto(StrEnum):
    """The values of `CodeNetworkAccessDto`; others are kept as received."""

    NONE = "none"
    LIMITED = "limited"


CodeNetworkAccessDtoLiteral: t.TypeAlias = t.Literal["none", "limited"]
"""The values of :class:`CodeNetworkAccessDto`, which arguments take as plain strings too."""
