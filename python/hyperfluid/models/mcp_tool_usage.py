# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mcp_call_counts import McpCallCounts


@dataclasses.dataclass(kw_only=True)
class McpToolUsage(BaseModel):
    """The `McpToolUsage` object."""

    counts: McpCallCounts

    server: str | None = None

    tool: str | None = None
    """Absent for the calls refused before the tool was found among the approved ones."""
