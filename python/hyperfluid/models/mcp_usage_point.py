# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mcp_call_counts import McpCallCounts


@dataclasses.dataclass(kw_only=True)
class McpUsagePoint(BaseModel):
    """One point of the chart. A bucket without a call has none."""

    counts: McpCallCounts

    start: datetime

    server: str | None = None
