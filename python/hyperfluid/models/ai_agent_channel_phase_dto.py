# this file is @generated
import typing as t

from ..serialization import StrEnum


class AiAgentChannelPhaseDto(StrEnum):
    """A channel's phase, as its gateway reports it."""

    CONNECTING = "Connecting"
    CONNECTED = "Connected"
    NEEDS_LOGIN = "NeedsLogin"
    DEGRADED = "Degraded"
    DISABLED = "Disabled"


AiAgentChannelPhaseDtoLiteral: t.TypeAlias = t.Literal[
    "Connecting", "Connected", "NeedsLogin", "Degraded", "Disabled"
]
"""The values of :class:`AiAgentChannelPhaseDto`, which arguments take as plain strings too."""
