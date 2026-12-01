# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RedTeamFindingHandedOffLog(BaseModel):
    """Audit payload for a Red Team finding handed to a coding agent in the
    caller's workstation (ADR-0066 S10). Ids only: never the finding's text,
    never the prompt. The actor is the enclosing request's `oauth_id`."""

    finding_id: UUID
    """The record (`red_team_findings.id`)."""

    harbor_id: UUID

    repository_id: UUID

    run_id: UUID

    code_session_id: UUID | None = None
    """The Code session started from the finding."""

    identity_id: UUID | None = None
    """Its identity, absent on an ad hoc run's record."""

    workstation_id: UUID | None = None
    """The caller's workstation the prompt was placed in."""
