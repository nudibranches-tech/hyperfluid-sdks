# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_scm_provider import RedTeamScmProvider


@dataclasses.dataclass(kw_only=True)
class RedTeamRepositoryResponse(BaseModel):
    """The `RedTeamRepositoryResponse` object."""

    attested_at: datetime

    attested_by: UUID

    created_at: datetime

    harbor_id: UUID

    id: UUID

    organization_id: UUID

    provider: RedTeamScmProvider

    tracked_ref: str

    url: str

    active_run_id: UUID | None = None
    """The run in flight on this repository, if any (one at a time, D7)."""

    scm_secret_id: UUID | None = None
