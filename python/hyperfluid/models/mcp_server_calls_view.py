# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mcp_server_call import McpServerCall
    from .mcp_usage_freshness import McpUsageFreshness


@dataclasses.dataclass(kw_only=True)
class McpServerCallsView(BaseModel):
    """Recent calls of one server, newest first."""

    calls: list[McpServerCall]

    complete_through: datetime
    """Calls made after may be missing."""

    freshness: McpUsageFreshness

    since: datetime
    """Calls made before are not listed."""

    next_cursor: str | None = None
    """Give it as `cursor` for the next page. Absent on the last one."""
