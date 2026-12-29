# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ModelUsageTimePoint(BaseModel):
    """One point of the consumption-over-time series, for a single model."""

    input_tokens: int

    model: str

    output_tokens: int

    ts: int
