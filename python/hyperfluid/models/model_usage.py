# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ModelUsage(BaseModel):
    """Token totals grouped by model."""

    audio_seconds: int
    """Seconds of audio this model transcribed in the window."""

    decisions: int
    """Decisions this model answered in the window."""

    input_tokens: int

    model: str

    output_tokens: int

    request_count: int
