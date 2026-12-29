# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PrincipalUsageTimePoint(BaseModel):
    """One point of the consumption-over-time series, for a single principal."""

    input_tokens: int

    output_tokens: int

    principal_id: str

    principal_type: str

    ts: int

    key_prefix: str | None = None

    name: str | None = None
