# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mcp_server_changed_log import McpServerChangedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventMcpServerChangedVariant(BaseModel):
    """A member changed a tool server of their organization on the MCP gateway: what
    it enables, its credential, whether it runs. Written before the change. The actor is the
    request's `oauth_id`; the catalog itself is changed by `PlatformAdminAction`."""

    data: McpServerChangedLog

    type: t.Literal["mcp_server_changed"] = "mcp_server_changed"
