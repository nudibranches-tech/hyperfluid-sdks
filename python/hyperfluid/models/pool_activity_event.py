# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PoolActivityEvent(BaseModel):
    """The `PoolActivityEvent` object."""

    kind: str

    time: int
    """Milliseconds since the epoch."""

    client_id: str | None = None

    error: str | None = None

    user_id: str | None = None
