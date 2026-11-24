# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_coverage_counts import RedTeamCoverageCounts
    from .red_team_severity_counts import RedTeamSeverityCounts
    from .red_team_verdict_counts import RedTeamVerdictCounts


@dataclasses.dataclass(kw_only=True)
class RedTeamRunSummary(BaseModel):
    """Counts per verdict, per severity and per coverage status, computed by the
    console from validated rows (never taken from the bundle). The only shape
    of a run's results `red_team:read` sees."""

    coverage: RedTeamCoverageCounts

    secrets_redacted: int

    severities: RedTeamSeverityCounts

    verdicts: RedTeamVerdictCounts
