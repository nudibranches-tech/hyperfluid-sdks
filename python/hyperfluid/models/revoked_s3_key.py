# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RevokedS3Key(BaseModel):
    """The `RevokedS3Key` object."""

    also_revoked: list[str]
    """Keys the published floor cuts along with this one -- every key for the
    same principal at a lower epoch. The floor is a minimum, so it cannot
    spare them, and reporting them is the only way the caller learns."""

    effective_within_seconds: int

    id: UUID

    revoked_at: datetime
