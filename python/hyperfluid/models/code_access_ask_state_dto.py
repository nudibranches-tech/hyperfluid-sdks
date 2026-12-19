# this file is @generated
import typing as t

from ..serialization import StrEnum


class CodeAccessAskStateDto(StrEnum):
    """The values of `CodeAccessAskStateDto`; others are kept as received."""

    PENDING = "pending"
    GRANTED = "granted"
    DENIED = "denied"
    CANCELLED = "cancelled"
    REVOKED = "revoked"


CodeAccessAskStateDtoLiteral: t.TypeAlias = t.Literal[
    "pending", "granted", "denied", "cancelled", "revoked"
]
"""The values of :class:`CodeAccessAskStateDto`, which arguments take as plain strings too."""
