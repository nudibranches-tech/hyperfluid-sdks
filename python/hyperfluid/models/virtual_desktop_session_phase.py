# this file is @generated
import typing as t

from ..serialization import StrEnum


class VirtualDesktopSessionPhase(StrEnum):
    """Which step of a virtual desktop session a [`VirtualDesktopSessionLog`]
    records."""

    AUTHORIZED = "authorized"
    STARTED = "started"
    ENDED = "ended"
    BREAK_GLASS = "break_glass"


VirtualDesktopSessionPhaseLiteral: t.TypeAlias = t.Literal[
    "authorized", "started", "ended", "break_glass"
]
"""The values of :class:`VirtualDesktopSessionPhase`, which arguments take as plain strings too."""
