# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_severity import RedTeamSeverity
    from .red_team_triage_state import RedTeamTriageState
    from .verdict import Verdict


@dataclasses.dataclass(kw_only=True)
class RedTeamIdentityResponse(BaseModel):
    """The `RedTeamIdentityResponse` object."""

    absent_from_last_complete_run: bool
    """The latest complete, unscoped tracked run of the repository did not
    report this finding. Absence is never "fixed": only a member closes a
    finding (D9)."""

    fingerprint: str

    first_seen_run_id: UUID

    id: UUID

    last_seen_run_id: UUID

    last_verdict: Verdict

    repository_id: UUID

    title: str

    accepted_until: datetime | None = None

    last_overall_severity: RedTeamSeverity | None = None

    owner_validated_at: datetime | None = None

    owner_validated_by: UUID | None = None
    """A member validated this `needs_validation` lead by following its
    plan. The verdict the audit produced is unchanged."""

    triage_at: datetime | None = None

    triage_by: UUID | None = None

    triage_reason: str | None = None
    """The reason of the last triage change, as the member wrote it
    (scrubbed). The full trail is `GET /findings/{identity_id}/events`."""

    triage_state: RedTeamTriageState | None = None
