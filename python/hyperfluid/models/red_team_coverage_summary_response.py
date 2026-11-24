# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_coverage_counts import RedTeamCoverageCounts


@dataclasses.dataclass(kw_only=True)
class RedTeamCoverageSummaryResponse(BaseModel):
    """The `RedTeamCoverageSummaryResponse` object."""

    coverage: RedTeamCoverageCounts

    run_id: UUID
