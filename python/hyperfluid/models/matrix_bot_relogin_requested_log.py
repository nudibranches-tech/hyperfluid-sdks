# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MatrixBotReloginRequestedLog(BaseModel):
    """Audit payload for a Matrix re-login request on an organization's alert bot
    (ADR-0069). The actor is the enclosing request's `oauth_id`."""

    bot: str
    """The bot's display name."""

    bot_id: UUID

    secret_ids: list[UUID]
    """The secrets the notifier is given again: the bot's password and its
    recovery key."""
