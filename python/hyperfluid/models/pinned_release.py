# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PinnedRelease(BaseModel):
    """The release an environment runs: what it is, who put it there and when."""

    id: UUID

    patch: int

    at: datetime | None = None
    """Absent when the pin did not record the time."""

    by: UUID | None = None
    """Absent when the pin did not record the person."""

    number: int | None = None
