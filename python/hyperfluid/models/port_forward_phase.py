# this file is @generated
import typing as t

from ..serialization import StrEnum


class PortForwardPhase(StrEnum):
    """Which moment of a port-forward session a [`PortForwardLog`] records."""

    OPENED = "opened"
    ACTIVE = "active"
    CLOSED = "closed"


PortForwardPhaseLiteral: t.TypeAlias = t.Literal["opened", "active", "closed"]
"""The values of :class:`PortForwardPhase`, which arguments take as plain strings too."""
