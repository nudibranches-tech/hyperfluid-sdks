# this file is @generated
import typing as t

from ..serialization import StrEnum


class EgressProtocolDto(StrEnum):
    """The values of `EgressProtocolDto`; others are kept as received."""

    TCP = "TCP"
    UDP = "UDP"


EgressProtocolDtoLiteral: t.TypeAlias = t.Literal["TCP", "UDP"]
"""The values of :class:`EgressProtocolDto`, which arguments take as plain strings too."""
