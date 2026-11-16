# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ai_agent_matrix_relogin_requested_log import AiAgentMatrixReloginRequestedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventAiAgentMatrixReloginRequestedVariant(BaseModel):
    """A user asked for an agent's Matrix bot to log in again (ADR-0058 §6): the
    operator then mounts the bot's password and recovery key in its channel
    gateway for a bounded time. Written after every accepted request, best-effort
    like the audit rows that follow a write already made (a failed write is
    logged, the request is not undone). Names the agent and the secrets, never a
    value."""

    data: AiAgentMatrixReloginRequestedLog

    type: t.Literal["ai_agent_matrix_relogin_requested"] = (
        "ai_agent_matrix_relogin_requested"
    )
