# this file is @generated
import typing as t

from ..serialization import StrEnum


class AiAgentMailboxPhaseDto(StrEnum):
    """Phase of the agent's mailbox, in managed mode."""

    PROVISIONING = "provisioning"
    READY = "ready"
    ERROR = "error"


AiAgentMailboxPhaseDtoLiteral: t.TypeAlias = t.Literal["provisioning", "ready", "error"]
"""The values of :class:`AiAgentMailboxPhaseDto`, which arguments take as plain strings too."""
