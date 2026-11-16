# this file is @generated
import typing as t

from ..serialization import StrEnum


class AiAgentWidgetPhaseDto(StrEnum):
    """The values of `AiAgentWidgetPhaseDto`; others are kept as received."""

    NOT_CONFIGURED = "NotConfigured"
    ACTIVE = "Active"
    DISABLED = "Disabled"
    AGENT_STOPPED = "AgentStopped"


AiAgentWidgetPhaseDtoLiteral: t.TypeAlias = t.Literal[
    "NotConfigured", "Active", "Disabled", "AgentStopped"
]
"""The values of :class:`AiAgentWidgetPhaseDto`, which arguments take as plain strings too."""
