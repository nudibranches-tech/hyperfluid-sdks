# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AiAgentSessionSummary(BaseModel):
    """One chat conversation in the list."""

    created_at: datetime

    id: UUID

    interface: str
    """Always `web` on this endpoint — carried through from the agent rather than
    stripped, so a client can assert it."""

    last_activity_at: datetime

    turns: int
    """Messages stored, counting both sides."""

    title: str | None = None
    """The opening question, or the mail subject for a thread. Absent for a
    conversation that has not been titled yet."""
