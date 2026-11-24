# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RedTeamScheduleDisabledLog(BaseModel):
    """Audit payload for a Red Team schedule the console disabled. The actor is
    the schedule's owner, the principal who lost the permission."""

    harbor_id: UUID

    reason: str
    """The closed reason recorded on the schedule (`owner_lost_permission`)."""

    repository_id: UUID

    schedule_id: UUID
