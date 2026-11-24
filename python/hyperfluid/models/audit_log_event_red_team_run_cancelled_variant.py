# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_run_cancelled_log import RedTeamRunCancelledLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventRedTeamRunCancelledVariant(BaseModel):
    """A Red Team run was cancelled by a member."""

    data: RedTeamRunCancelledLog

    type: t.Literal["red_team_run_cancelled"] = "red_team_run_cancelled"
