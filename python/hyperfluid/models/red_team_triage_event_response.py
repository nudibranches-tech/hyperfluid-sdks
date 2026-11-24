# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_triage_actor_kind import RedTeamTriageActorKind
    from .red_team_triage_event_kind import RedTeamTriageEventKind
    from .red_team_triage_state import RedTeamTriageState
    from .verdict import Verdict


@dataclasses.dataclass(kw_only=True)
class RedTeamTriageEventResponse(BaseModel):
    """One event of an identity's triage trail."""

    actor_kind: RedTeamTriageActorKind

    created_at: datetime

    id: UUID

    identity_id: UUID

    kind: RedTeamTriageEventKind

    to_state: RedTeamTriageState

    accepted_until: datetime | None = None

    actor_id: UUID | None = None
    """The member, for `user` and `service_account`; absent for a run or the
    sweep."""

    from_state: RedTeamTriageState | None = None

    from_verdict: Verdict | None = None

    reason: str | None = None

    run_id: UUID | None = None
    """The run, for `reopen` and `verdict_change`."""

    to_verdict: Verdict | None = None
