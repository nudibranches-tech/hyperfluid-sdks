# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PrincipalUsageTimePoint(BaseModel):
    """One point of the consumption-over-time series, for a single principal.

    Bucket geometry matches [`ModelUsageTimePoint`]. The principal fields carry
    the same identity and name-resolution semantics as [`PrincipalUsage`]:
    `name` is `None` for the unknown sentinel or a since-deleted principal, and
    `key_prefix` is populated for API keys only."""

    input_tokens: int

    output_tokens: int

    principal_id: str

    principal_type: str

    ts: int

    key_prefix: str | None = None

    name: str | None = None
