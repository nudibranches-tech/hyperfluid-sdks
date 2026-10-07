# this file is @generated
import typing as t

from ..serialization import StrEnum


class TestOciLoginFailureReason(StrEnum):
    """The values of `TestOciLoginFailureReason`; others are kept as received."""

    AUTH = "AUTH"
    NETWORK = "NETWORK"
    PROTOCOL = "PROTOCOL"


TestOciLoginFailureReasonLiteral: t.TypeAlias = t.Literal["AUTH", "NETWORK", "PROTOCOL"]
"""The values of :class:`TestOciLoginFailureReason`, which arguments take as plain strings too."""
