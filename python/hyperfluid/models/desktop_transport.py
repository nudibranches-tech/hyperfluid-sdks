# this file is @generated
import typing as t

from ..serialization import StrEnum


class DesktopTransport(StrEnum):
    """How a desktop is reached. One per desktop per boot: the other stack is
    installed and masked, and its network path is closed (C-BW-MODE-1)."""

    BLUEWARP = "bluewarp"
    RDP = "rdp"


DesktopTransportLiteral: t.TypeAlias = t.Literal["bluewarp", "rdp"]
"""The values of :class:`DesktopTransport`, which arguments take as plain strings too."""
