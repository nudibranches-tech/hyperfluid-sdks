# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_finding import RedTeamFinding
    from .red_team_severity import RedTeamSeverity
    from .verdict import Verdict


@dataclasses.dataclass(kw_only=True)
class RedTeamFindingResponse(BaseModel):
    """The `RedTeamFindingResponse` object."""

    fingerprint: str

    id: UUID

    record: RedTeamFinding

    run_id: UUID

    title: str

    verdict: Verdict

    identity_id: UUID | None = None
    """Absent on an `ad_hoc` run's finding."""

    overall_severity: RedTeamSeverity | None = None
