# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AlertEventDto(BaseModel):
    """The `AlertEventDto` object."""

    fired_at: datetime

    id: UUID

    resource_id: str

    resource_name: str

    severity: str

    signal: str

    status: str

    value_pct: float

    last_notified_at: datetime | None = None

    resolved_at: datetime | None = None
