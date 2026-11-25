# this file is @generated
import typing as t

from ..serialization import StrEnum


class PlatformUplinkActorKind(StrEnum):
    """Who wrote a [`PlatformUplinkEventLog`]."""

    PLATFORM_ADMIN = "platform_admin"
    UPLINK = "uplink"
    CONSOLE = "console"


PlatformUplinkActorKindLiteral: t.TypeAlias = t.Literal[
    "platform_admin", "uplink", "console"
]
"""The values of :class:`PlatformUplinkActorKind`, which arguments take as plain strings too."""
