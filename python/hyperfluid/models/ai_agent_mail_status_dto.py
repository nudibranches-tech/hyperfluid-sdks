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
    """Mail runtime state (PRD-006 FR7): mode, resolved address, and — managed
    mode only — a phase/message mirroring the owned `MailAccount`. Read-only,
    sourced verbatim from `AiAgent.status.mail` (the console never talks to
    Stalwart, ADR-0027 §2)."""

    mode: AiAgentMailModeDto

    address: str | None = None
    """The address the agent is reachable at. `None` in managed mode until
    the mailbox is provisioned."""

    message: str | None = None

    phase: AiAgentMailboxPhaseDto | None = None
