# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PendingPermission(BaseModel):
    """One opencode permission request that is CURRENTLY pending (awaiting a user
    decision), normalized into the same `{ id, sessionId, action, resources }`
    shape the frontend already derives from the live `permission.asked` event
    stream. The list endpoint returns ALL pending requests across ALL sessions
    of the workstation (parent + `task` sub-agents) so the browser can reconcile
    prompts it never saw on the socket (reconnect, connection gap) and so a
    prompt is never lost."""

    action: str
    """The permission being requested (e.g. `bash`, `external_directory`)."""

    id: str
    """Opencode permission request id (`per_...`); reply via the existing
    `.../permissions/{rid}/reply` route."""

    resources: list[str]
    """Human-readable subjects of the request: the request's `patterns` when
    present, else the single command / filepath from `metadata`, else empty."""

    session_id: str
    """Opencode session id (`ses_...`) the request belongs to — parent or a
    `task` sub-agent's child session."""
