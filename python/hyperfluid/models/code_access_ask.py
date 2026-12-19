# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_access_ask_state_dto import CodeAccessAskStateDto


@dataclasses.dataclass(kw_only=True)
class CodeAccessAsk(BaseModel):
    """One permission a session's agent asked its owner for, and what became of it."""

    created_at: datetime

    group_id: UUID
    """Shared by the permissions the agent asked for together."""

    id: UUID

    permission: str
    """The permission key (`container_app:read`)."""

    reason: str

    session_id: UUID

    state: CodeAccessAskStateDto

    agent_not_told: bool | None = None
    """On a decision's answer: the agent could not be told of it, the owner
    should write to it."""

    decided_at: datetime | None = None

    decision_note: str | None = None
    """The owner's note to the agent."""

    granted_scopes: list[str] | None = None
    """On a granted ask, the scopes granted, the one asked for or narrower
    ones; empty is organization-wide. The access lasts until the session is
    deleted."""

    owner_can_grant: bool | None = None
    """On a pending ask listed by the session's owner who may decide it:
    whether they hold the permission on the scope asked for, so they can
    give it as asked."""

    resume_id: UUID | None = None
    """The queued message that resumes the agent with its group's decisions,
    until delivered: the agent acknowledges it once it read them itself."""

    scope: str | None = None
    """The scope asked for; absent is organization-wide."""
