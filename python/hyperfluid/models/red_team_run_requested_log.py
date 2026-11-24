# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RedTeamRunRequestedLog(BaseModel):
    """Audit payload for a requested Red Team run. Never a finding, a URL or a
    ref: the run row holds those."""

    harbor_id: UUID

    lineage: str
    """`tracked` or `ad_hoc`."""

    repository_id: UUID

    run_id: UUID

    trigger: str
    """`manual`, `schedule`, `retest` or `api`."""

    scm_secret_id: UUID | None = None
