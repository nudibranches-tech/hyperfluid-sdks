# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_run_requested_log import RedTeamRunRequestedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventRedTeamRunRequestedVariant(BaseModel):
    """A Red Team run was requested. Names its lineage and the organization
    SCM secret the run will use, so every use of the organization's
    credential names who asked."""

    data: RedTeamRunRequestedLog

    type: t.Literal["red_team_run_requested"] = "red_team_run_requested"
