# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_findings_exported_log import RedTeamFindingsExportedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventRedTeamFindingsExportedVariant(BaseModel):
    """A Red Team run's findings were exported (SARIF or JSON). Ids, the
    format and a count: never a finding."""

    data: RedTeamFindingsExportedLog

    type: t.Literal["red_team_findings_exported"] = "red_team_findings_exported"
