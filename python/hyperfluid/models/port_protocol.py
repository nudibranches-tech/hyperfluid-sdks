# this file is @generated
import typing as t

from ..serialization import StrEnum


class PortProtocol(StrEnum):
    """L4 protocol of a `ContainerApp` port, mapping 1:1 to `ServicePort.protocol`."""

    TCP = "TCP"
    UDP = "UDP"
    SCTP = "SCTP"


PortProtocolLiteral: t.TypeAlias = t.Literal["TCP", "UDP", "SCTP"]
"""The values of :class:`PortProtocol`, which arguments take as plain strings too."""
