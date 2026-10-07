# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ai_agent_mail_status_dto import AiAgentMailStatusDto


@dataclasses.dataclass(kw_only=True)
class AiAgentStatusResponse(BaseModel):
    """The `AiAgentStatusResponse` object."""

    phase: str
    """Operator-reported phase: Pending, Provisioning, AwaitingServiceAccount,
    AwaitingRuntime, Running, Failed, Terminating."""

    mail: AiAgentMailStatusDto | None = None

    message: str | None = None
    """Human-readable detail for the current phase."""
