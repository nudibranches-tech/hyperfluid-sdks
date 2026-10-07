# this file is @generated
import typing as t

from ..serialization import StrEnum


class AppProtocol(StrEnum):
    """L7 protocol of a `ContainerApp` port, mapping to `ServicePort.appProtocol`
    using the values gateways recognise.

    Only HTTP for now: the platform ingress terminates HTTP(S) and there is no
    listener for anything else. `TCPRoute`/`UDPRoute` exposure arrives with the
    Cilium 1.20 upgrade (#3769), which is when this enum grows."""

    HTTP = "http"


AppProtocolLiteral: t.TypeAlias = t.Literal["http"]
"""The values of :class:`AppProtocol`, which arguments take as plain strings too."""
