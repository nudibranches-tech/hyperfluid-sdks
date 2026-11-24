# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_severity_counts import RedTeamSeverityCounts
    from .red_team_verdict_counts import RedTeamVerdictCounts


@dataclasses.dataclass(kw_only=True)
class RedTeamEnvironmentOverview(BaseModel):
    """The `RedTeamEnvironmentOverview` object."""

    active_runs: int

    harbor_id: UUID

    open_findings: RedTeamVerdictCounts

    open_severities: RedTeamSeverityCounts

    repositories: int

    runs_this_month: int
