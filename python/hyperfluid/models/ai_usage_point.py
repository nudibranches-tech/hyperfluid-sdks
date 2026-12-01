# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AiUsagePoint(BaseModel):
    """The `AiUsagePoint` object."""

    input_tokens: int

    output_tokens: int

    request_count: int

    ts: datetime
