# this file is @generated
import typing as t

from ..serialization import StrEnum


class NetworkProtocol(StrEnum):
    """The values of `NetworkProtocol`; others are kept as received."""

    TCP = "TCP"
    UDP = "UDP"
    SCTP = "SCTP"
    ICMP = "ICMP"
    OTHER = "OTHER"


NetworkProtocolLiteral: t.TypeAlias = t.Literal["TCP", "UDP", "SCTP", "ICMP", "OTHER"]
"""The values of :class:`NetworkProtocol`, which arguments take as plain strings too."""
