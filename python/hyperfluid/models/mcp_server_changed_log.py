# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mcp_server_action import McpServerAction
    from .mcp_server_change_outcome import McpServerChangeOutcome


@dataclasses.dataclass(kw_only=True)
class McpServerChangedLog(BaseModel):
    """Audit payload for a change of one of the organization's tool servers. Never a credential: only
    that one was set, and for which address."""

    action: McpServerAction

    attempt_id: UUID

    catalog_entry: str
    """The catalog entry the server uses."""

    outcome: McpServerChangeOutcome

    resource_id: str
    """The server's name, named `resource_id` so the audit-log API's
    `event->'data'->>'resource_id'` filter reaches this event."""

    details: dict[str, str] | None = None
    """What changed, field by field."""
