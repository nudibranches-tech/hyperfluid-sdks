# this file is @generated
import typing as t

from ..serialization import StrEnum


class AiAgentMailboxPhaseDto(StrEnum):
    """Managed-mode mailbox phase (PRD-006 FR7), mirroring the owned
    `MailAccount`'s status."""

    PROVISIONING = "provisioning"
    READY = "ready"
    ERROR = "error"


AiAgentMailboxPhaseDtoLiteral: t.TypeAlias = t.Literal["provisioning", "ready", "error"]
"""The values of :class:`AiAgentMailboxPhaseDto`, which arguments take as plain strings too."""
