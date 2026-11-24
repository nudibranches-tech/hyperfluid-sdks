# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_severity import RedTeamSeverity


@dataclasses.dataclass(kw_only=True)
class ScoredReason(BaseModel):
    """The `ScoredReason` object."""

    reason: str

    score: RedTeamSeverity
