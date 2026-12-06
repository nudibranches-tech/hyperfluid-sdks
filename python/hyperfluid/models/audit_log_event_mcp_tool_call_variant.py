# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mcp_tool_call_log import McpToolCallLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventMcpToolCallVariant(BaseModel):
    """An agent called a tool on the organization's MCP server (ADR-0086)."""

    data: McpToolCallLog

    type: t.Literal["mcp_tool_call"] = "mcp_tool_call"
