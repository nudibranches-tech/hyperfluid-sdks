# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mcp_usage_freshness import McpUsageFreshness


@dataclasses.dataclass(kw_only=True)
class McpUsageCoverage(BaseModel):
    """The part of the period the numbers stand for. Outside of it nothing is known:
    show no zero there."""

    counted_from: datetime

    counted_through: datetime

    freshness: McpUsageFreshness
