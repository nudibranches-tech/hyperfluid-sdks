# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_profile import RedTeamProfile
    from .red_team_schedule_refusal import RedTeamScheduleRefusal


@dataclasses.dataclass(kw_only=True)
class RedTeamScheduleResponse(BaseModel):
    """The `RedTeamScheduleResponse` object."""

    created_at: datetime

    cron: str

    enabled: bool

    harbor_id: UUID

    id: UUID

    organization_id: UUID

    owned_by: UUID
    """The member the schedule's runs are attributed to."""

    profile: RedTeamProfile

    repository_id: UUID

    scope_paths: list[str]

    updated_at: datetime

    budget: int | None = None

    last_fired_at: datetime | None = None

    last_refusal: RedTeamScheduleRefusal | None = None

    last_run_id: UUID | None = None

    model: str | None = None
    """The model each run requests; absent: the platform default."""

    next_run_at: datetime | None = None
