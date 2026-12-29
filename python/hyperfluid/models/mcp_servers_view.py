# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mcp_offered_server import McpOfferedServer
    from .mcp_server_summary import McpServerSummary


@dataclasses.dataclass(kw_only=True)
class McpServersView(BaseModel):
    """The `McpServersView` object."""

    offered: list[McpOfferedServer]

    servers: list[McpServerSummary]

    write_tools_allowed: bool
