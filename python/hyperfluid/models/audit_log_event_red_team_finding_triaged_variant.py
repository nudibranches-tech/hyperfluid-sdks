# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_finding_triaged_log import RedTeamFindingTriagedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventRedTeamFindingTriagedVariant(BaseModel):
    """A member changed a Red Team finding's triage state, or recorded their
    validation of a `needs_validation` lead. Ids and states only: the
    reason stays in the module's triage trail."""

    data: RedTeamFindingTriagedLog

    type: t.Literal["red_team_finding_triaged"] = "red_team_finding_triaged"
