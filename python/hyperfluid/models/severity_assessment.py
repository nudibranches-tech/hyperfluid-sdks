# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_severity import RedTeamSeverity
    from .scored_reason import ScoredReason


@dataclasses.dataclass(kw_only=True)
class SeverityAssessment(BaseModel):
    """The `SeverityAssessment` object."""

    impact: ScoredReason

    likelihood: ScoredReason

    overall_severity: RedTeamSeverity
