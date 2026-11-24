# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_schedule_disabled_log import RedTeamScheduleDisabledLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventRedTeamScheduleDisabledVariant(BaseModel):
    """A Red Team schedule was disabled because its owner no longer holds
    `red_team:manage` on its environment (ADR-0066 D8, LIF-7)."""

    data: RedTeamScheduleDisabledLog

    type: t.Literal["red_team_schedule_disabled"] = "red_team_schedule_disabled"
