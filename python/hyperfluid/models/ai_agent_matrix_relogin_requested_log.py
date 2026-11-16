# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AiAgentMatrixReloginRequestedLog(BaseModel):
    """Audit payload for a Matrix re-login request on an AI agent. The actor is the
    enclosing request's `oauth_id`."""

    agent: str
    """The agent's object name (`AiAgent` CR)."""

    ai_agent_id: UUID

    secret_ids: list[UUID]
    """The secrets the gateway is given again: the bot's password and its
    recovery key."""
