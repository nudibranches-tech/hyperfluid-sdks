# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class NextflowRunCountsResponse(BaseModel):
    """Aggregate run counts on a `NextflowResponse` - always from the same
    `LEFT JOIN`/subquery the row itself came from, never a follow-up query."""

    active: int
    """Runs in `Pending` or `Running`."""

    total: int
