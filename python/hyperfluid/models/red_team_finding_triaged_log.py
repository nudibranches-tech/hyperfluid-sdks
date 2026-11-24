# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RedTeamFindingTriagedLog(BaseModel):
    """Audit payload for a member's triage of a Red Team finding (ADR-0066 S6).
    Ids, states and the acceptance date only: never the finding's text, and
    never the member's reason (the module's triage trail holds it)."""

    from_state: str
    """`open`, `accepted_risk`, `fixed` or `false_positive`."""

    harbor_id: UUID

    identity_id: UUID
    """The finding identity (`red_team_finding_identities.id`)."""

    repository_id: UUID

    to_state: str

    accepted_until: datetime | None = None

    owner_validated: bool | None = None
    """Present on an owner validation: `true` recorded, `false` withdrawn."""
