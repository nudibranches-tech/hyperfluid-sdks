# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RedTeamFindingsExportedLog(BaseModel):
    """Audit payload for an export of a Red Team run's findings. The actor is
    the enclosing request's `oauth_id`."""

    findings: int
    """How many records the export carried."""

    format: str
    """`sarif` or `json`."""

    harbor_id: UUID

    repository_id: UUID

    run_id: UUID
