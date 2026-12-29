# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mcp_call_counts import McpCallCounts
    from .mcp_caller import McpCaller


@dataclasses.dataclass(kw_only=True)
class McpCallerUsage(BaseModel):
    """The `McpCallerUsage` object."""

    caller: McpCaller

    counts: McpCallCounts
