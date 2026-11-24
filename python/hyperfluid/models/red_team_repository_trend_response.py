# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_trend_point import RedTeamTrendPoint


@dataclasses.dataclass(kw_only=True)
class RedTeamRepositoryTrendResponse(BaseModel):
    """A repository's history: its tracked runs that stored results, newest
    first. Ad hoc runs never count (D9)."""

    points: list[RedTeamTrendPoint]

    repository_id: UUID
