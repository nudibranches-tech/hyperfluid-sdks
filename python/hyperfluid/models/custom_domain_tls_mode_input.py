# this file is @generated
import typing as t

from ..serialization import StrEnum


class CustomDomainTlsModeInput(StrEnum):
    """The values of `CustomDomainTlsModeInput`; others are kept as received."""

    ACME = "acme"
    SECRET = "secret"


CustomDomainTlsModeInputLiteral: t.TypeAlias = t.Literal["acme", "secret"]
"""The values of :class:`CustomDomainTlsModeInput`, which arguments take as plain strings too."""
