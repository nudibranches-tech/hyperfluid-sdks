# this file is @generated
import typing as t

from ..serialization import StrEnum


class DomainVerificationStateDto(StrEnum):
    """The values of `DomainVerificationStateDto`; others are kept as received."""

    PENDING = "pending"
    VERIFIED = "verified"


DomainVerificationStateDtoLiteral: t.TypeAlias = t.Literal["pending", "verified"]
"""The values of :class:`DomainVerificationStateDto`, which arguments take as plain strings too."""
