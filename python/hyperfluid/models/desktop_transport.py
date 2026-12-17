# this file is @generated
import typing as t

from ..serialization import StrEnum


class DesktopTransport(StrEnum):
    """How a desktop is reached, or was: a new start is always Bluewarp
    (ADR-0097)."""

    BLUEWARP = "bluewarp"
    RDP = "rdp"


DesktopTransportLiteral: t.TypeAlias = t.Literal["bluewarp", "rdp"]
"""The values of :class:`DesktopTransport`, which arguments take as plain strings too."""
