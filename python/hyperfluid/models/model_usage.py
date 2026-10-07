# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ModelUsage(BaseModel):
    """Token totals grouped by model."""

    input_tokens: int

    model: str

    output_tokens: int

    request_count: int
