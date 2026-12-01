# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .usage_source import UsageSource


@dataclasses.dataclass(kw_only=True)
class UsageSummary(BaseModel):
    """Aggregate token totals for a query window."""

    audio_seconds: int
    """Seconds of audio transcribed in the window."""

    decisions: int
    """Decisions answered in the window: one per question of a successful
    decision request."""

    input_tokens: int

    output_tokens: int

    request_count: int

    source: UsageSource

    total_tokens: int
