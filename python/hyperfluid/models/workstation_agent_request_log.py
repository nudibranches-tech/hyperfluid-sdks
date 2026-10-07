# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .agent_request_kind import AgentRequestKind


@dataclasses.dataclass(kw_only=True)
class WorkstationAgentRequestLog(BaseModel):
    """Audit payload for a request made of the agent inside a dev workstation.

    The prompt is stored verbatim. Unlike terminal input there is no echo to
    correlate and no password prompt to protect against: this text was typed
    into a chat box and sent to a third-party model, so recording it discloses
    nothing to the organization that the model provider was not already given."""

    attachment_count: int
    """Images attached to the turn. The count is audit signal; the bytes are
    never recorded, since a screenshot store is not what was asked for and
    would dwarf everything else in the table."""

    content: str
    """What the user asked, truncated to [`MAX_RECORDED_PROMPT_CHARS`]."""

    content_truncated: bool

    kind: AgentRequestKind

    resource_id: str
    """Also `resource_id`, so the audit-log API's existing
    `event->'data'->>'resource_id'` filter reaches these rows."""

    workstation_id: UUID

    workstation_name: str

    agent: str | None = None
    """opencode agent/mode the turn ran under (`build`, `plan`…)."""

    model: str | None = None
    """`providerID/modelID` the turn was sent to."""

    session_id: str | None = None
    """opencode session the turn belongs to. `None` for a request that is not
    session-scoped."""
