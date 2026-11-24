# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RedTeamRepositoryRegisteredLog(BaseModel):
    """Audit payload for a Red Team repository registration (ADR-0066). The actor
    is the enclosing request's `oauth_id`; ids and the tracked ref only."""

    attested: bool
    """The registrant attested the organization is authorised to audit it."""

    harbor_id: UUID

    repository_id: UUID

    tracked_ref: str

    scm_secret_id: UUID | None = None
    """The organization SCM secret registered with it; absent for an
    anonymous public clone."""
