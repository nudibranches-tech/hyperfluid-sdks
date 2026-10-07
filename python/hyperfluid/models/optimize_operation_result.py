# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class OptimizeOperationResult(BaseModel):
    """One operation (compaction, expiry, orphan removal, analyze) on one table."""

    duration_ms: int

    name: str

    status: str
    """`ok`, `failed` or `skipped`."""

    error: str | None | Unset = UNSET
