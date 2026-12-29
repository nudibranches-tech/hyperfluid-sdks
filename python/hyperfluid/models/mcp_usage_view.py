# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mcp_call_counts import McpCallCounts
    from .mcp_caller_usage import McpCallerUsage
    from .mcp_server_usage import McpServerUsage
    from .mcp_tool_usage import McpToolUsage
    from .mcp_usage_coverage import McpUsageCoverage
    from .mcp_usage_point import McpUsagePoint


@dataclasses.dataclass(kw_only=True)
class McpUsageView(BaseModel):
    """Tool calls of the organization. They use no tokens and no credits."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    bucket_seconds: int

    callers: list[McpCallerUsage]
    """The 50 that call the most."""

    coverage: McpUsageCoverage

    from_: datetime
    """The period read, in whole hours."""

    more_callers: bool
    """Whether there are others."""

    more_tools: bool
    """Whether there are others."""

    series: list[McpUsagePoint]

    servers: list[McpServerUsage]

    to: datetime

    tools: list[McpToolUsage]
    """The 50 most called."""

    totals: McpCallCounts
