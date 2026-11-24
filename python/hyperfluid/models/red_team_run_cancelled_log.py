# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RedTeamRunCancelledLog(BaseModel):
    """Audit payload for a cancelled Red Team run."""

    harbor_id: UUID

    repository_id: UUID

    run_id: UUID
