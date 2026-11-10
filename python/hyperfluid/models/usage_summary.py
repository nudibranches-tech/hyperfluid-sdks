# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class UsageSummary(BaseModel):
    """Aggregate token totals for a query window."""

    decisions: int
    """Decisions answered in the window: one per question of a successful
    decision request."""

    input_tokens: int

    output_tokens: int

    request_count: int

    total_tokens: int
