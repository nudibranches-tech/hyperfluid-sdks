# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MirrorRunResponse(BaseModel):
    """Last run of a proxy's mirror warm-up."""

    images_failed: int

    images_ok: int

    last_run_at: datetime

    last_error: str | None = None
    """First failure of the run; absent when every image synced."""
