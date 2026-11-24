# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_lineage import RedTeamLineage
    from .red_team_profile import RedTeamProfile
    from .red_team_run_state import RedTeamRunState


@dataclasses.dataclass(kw_only=True)
class RedTeamExportedRun(BaseModel):
    """The run, as the JSON export describes it."""

    created_at: datetime

    git_ref: str
    """The ref the run audited: the requester's, else the tracked one."""

    harbor_id: UUID

    id: UUID

    lineage: RedTeamLineage

    profile: RedTeamProfile

    repository_id: UUID

    repository_url: str

    status: RedTeamRunState

    finished_at: datetime | None = None

    skill_commit: str | None = None

    source_commit: str | None = None
