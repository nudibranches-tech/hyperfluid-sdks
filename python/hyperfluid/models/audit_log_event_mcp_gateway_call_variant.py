# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mcp_gateway_call_log import McpGatewayCallLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventMcpGatewayCallVariant(BaseModel):
    """A call the MCP gateway governed: its intent, its outcome or its refusal."""

    data: McpGatewayCallLog

    type: t.Literal["mcp_gateway_call"] = "mcp_gateway_call"
