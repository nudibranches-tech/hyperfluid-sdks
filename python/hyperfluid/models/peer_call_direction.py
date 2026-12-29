# this file is @generated
import typing as t

from ..serialization import StrEnum


class PeerCallDirection(StrEnum):
    """Who called whom."""

    INBOUND = "inbound"
    OUTBOUND = "outbound"


PeerCallDirectionLiteral: t.TypeAlias = t.Literal["inbound", "outbound"]
"""The values of :class:`PeerCallDirection`, which arguments take as plain strings too."""
