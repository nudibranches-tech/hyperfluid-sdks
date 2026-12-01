# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ai_usage_breakdown_row import AiUsageBreakdownRow
    from .usage_source import UsageSource


@dataclasses.dataclass(kw_only=True)
class AiUsageBreakdownResponse(BaseModel):
    """The `AiUsageBreakdownResponse` object."""

    rows: list[AiUsageBreakdownRow]
    """By total tokens, descending; at most 500."""

    source: UsageSource
