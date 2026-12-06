# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mcp_tool_call_outcome import McpToolCallOutcome


@dataclasses.dataclass(kw_only=True)
class McpToolCallLog(BaseModel):
    """An agent called a tool on the organization's MCP server."""

    actor: UUID
    """The signed-in user's Keycloak subject."""

    arguments: dict[str, t.Any]
    """The tool's arguments, redacted."""

    client: str
    """The agent's OAuth client (`hf-mcp`, `hf-mcp-hosted`)."""

    duration_ms: int

    organization_id: UUID

    outcome: McpToolCallOutcome

    request_id: str

    resource_id: str
    """`<organization id>/<tool>`."""

    tool: str

    detail: str | None = None
    """A short reason when the outcome is not `succeeded`."""

    status: int | None = None
    """The HTTP status the operation answered with, when it was reached."""
