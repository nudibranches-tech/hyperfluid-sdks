# this file is @generated
import typing as t

from ..serialization import StrEnum


class PortForwardPrincipalKind(StrEnum):
    """Which kind of principal a port-forward session runs as."""

    USER = "user"
    SERVICE_ACCOUNT = "service_account"


PortForwardPrincipalKindLiteral: t.TypeAlias = t.Literal["user", "service_account"]
"""The values of :class:`PortForwardPrincipalKind`, which arguments take as plain strings too."""
