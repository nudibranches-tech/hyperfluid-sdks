# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_incomplete_reason import RedTeamIncompleteReason
    from .red_team_lineage import RedTeamLineage
    from .red_team_principal_kind import RedTeamPrincipalKind
    from .red_team_prior_context import RedTeamPriorContext
    from .red_team_profile import RedTeamProfile
    from .red_team_run_activity_response import RedTeamRunActivityResponse
    from .red_team_run_failure import RedTeamRunFailure
    from .red_team_run_progress_response import RedTeamRunProgressResponse
    from .red_team_run_state import RedTeamRunState
    from .red_team_run_summary import RedTeamRunSummary
    from .red_team_run_trigger import RedTeamRunTrigger


@dataclasses.dataclass(kw_only=True)
class RedTeamRunResponse(BaseModel):
    """One run, as `red_team:read` sees it."""

    created_at: datetime

    deadline_at: datetime

    harbor_id: UUID

    id: UUID

    key_revoked: bool

    lineage: RedTeamLineage

    organization_id: UUID

    prior_context: RedTeamPriorContext

    profile: RedTeamProfile

    repository_id: UUID

    requested_by: UUID

    requested_by_kind: RedTeamPrincipalKind

    scope_paths: list[str]
    """Empty on a re-test: its scope is the file paths of a finding record,
    which only `red_team:findings_read` reads."""

    status: RedTeamRunState

    trigger: RedTeamRunTrigger

    activity: RedTeamRunActivityResponse | None = None

    agents_spent: int | None = None

    budget_requested: int | None = None

    budget_resolved: int | None = None

    failure_reason: RedTeamRunFailure | None = None

    finished_at: datetime | None = None

    image_resolved: str | None = None

    incomplete_reason: RedTeamIncompleteReason | None = None

    model_requested: str | None = None

    model_resolved: str | None = None

    progress: RedTeamRunProgressResponse | None = None

    ref: str | None = None
    """Absent: the repository's tracked ref."""

    scope_diff_base: str | None = None

    skill_commit: str | None = None

    skill_commit_mismatch: bool | None = None

    source_commit: str | None = None
    """The commit the clone step reported (hex)."""

    started_at: datetime | None = None

    summary: RedTeamRunSummary | None = None
