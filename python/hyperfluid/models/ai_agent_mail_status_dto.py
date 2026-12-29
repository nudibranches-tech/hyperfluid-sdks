# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ai_agent_mail_mode_dto import AiAgentMailModeDto
    from .ai_agent_mailbox_phase_dto import AiAgentMailboxPhaseDto


@dataclasses.dataclass(kw_only=True)
class AiAgentMailStatusDto(BaseModel):
    """State of the agent's mail: mode, address and, in managed mode, the phase and message of its
    mailbox. Read-only."""

    mode: AiAgentMailModeDto

    address: str | None = None
    """The address the agent is reachable at. Absent in managed mode until
    the mailbox is provisioned."""

    message: str | None = None

    phase: AiAgentMailboxPhaseDto | None = None
