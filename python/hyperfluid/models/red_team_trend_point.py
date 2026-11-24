# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_profile import RedTeamProfile
    from .red_team_run_state import RedTeamRunState
    from .red_team_run_summary import RedTeamRunSummary
    from .red_team_run_trigger import RedTeamRunTrigger


@dataclasses.dataclass(kw_only=True)
class RedTeamTrendPoint(BaseModel):
    """One tracked run of the repository that stored results."""

    created_at: datetime

    profile: RedTeamProfile

    run_id: UUID

    scoped: bool
    """A scoped or diff run covered part of the repository: its counts do
    not compare with a full run's."""

    status: RedTeamRunState

    trigger: RedTeamRunTrigger

    finished_at: datetime | None = None

    source_commit: str | None = None

    summary: RedTeamRunSummary | None = None
