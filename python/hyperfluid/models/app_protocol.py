# this file is @generated
import typing as t

from ..serialization import StrEnum


class AppProtocol(StrEnum):
    """L7 protocol of a `ContainerApp` port, mapping to `ServicePort.appProtocol`
    using the values gateways recognise."""

    HTTP = "http"


AppProtocolLiteral: t.TypeAlias = t.Literal["http"]
"""The values of :class:`AppProtocol`, which arguments take as plain strings too."""
