# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .session_workspace import SessionWorkspace


@dataclasses.dataclass(kw_only=True)
class SessionSummary(BaseModel):
    """A session row for the chat session rail. `title` is whatever opencode
    stored at create time — for our sessions that is the agent preset name
    (e.g. "Code Helper"), so the rail reads as a list of named conversations
    instead of opaque ids."""

    created_at: str
    """ISO-8601 created timestamp from opencode's `time.created` (epoch ms)."""

    id: str
    """Opencode session id (`ses_...`)."""

    title: str
    """Human title set at create time; empty if opencode had none."""

    busy: bool | None = None
    """opencode works on the session now (`GET /session/status`): the rail keeps the list fresh
    while one does, so a session started meanwhile outside this chat appears. Absent
    when idle, or when opencode's status could not be read."""

    directory: str | None = None

    parent_id: str | None = None
    """Parent session id when this is a `task` sub-agent's child session
    (opencode's `parentID`). Lets the frontend scope prompts to a session's
    family and keep child sessions out of the rail."""

    workspace: SessionWorkspace | None = None
