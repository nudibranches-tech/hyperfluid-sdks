# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TinyQueryLimitsResponse(BaseModel):
    """Timeout range the execute endpoint accepts, in seconds."""

    default_timeout_seconds: int

    max_timeout_seconds: int

    min_timeout_seconds: int
