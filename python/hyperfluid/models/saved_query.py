# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .schedule_state import ScheduleState


@dataclasses.dataclass(kw_only=True)
class SavedQuery(BaseModel):
    """The `SavedQuery` object."""

    created_at: datetime

    created_by: UUID

    data_dock_id: UUID

    id: UUID

    organization_id: UUID

    sql_text: str

    tags: list[str]

    title: str

    updated_at: datetime

    visibility: str

    description: str | None = None

    schedule: ScheduleState | None = None
