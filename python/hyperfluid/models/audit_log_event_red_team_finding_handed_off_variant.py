# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_finding_handed_off_log import RedTeamFindingHandedOffLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventRedTeamFindingHandedOffVariant(BaseModel):
    """The `AuditLogEventRedTeamFindingHandedOffVariant` object."""

    data: RedTeamFindingHandedOffLog

    type: t.Literal["red_team_finding_handed_off"] = "red_team_finding_handed_off"
