# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class LlmAsyncLimits(BaseModel):
    """The limits the plane runs under, as the console config holds them. Read-only here: the
    console shows them next to the live counts. `Default` is the fallback values only."""

    max_batch_lines: int

    max_completion_window_hours: int

    max_file_bytes: int

    max_queued_items_per_org: int

    max_stored_bytes_per_org: int

    metadata_retention_days: int

    per_org_in_flight: int
