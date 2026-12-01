# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AccessRequestApplyFailedLog(BaseModel):
    """Applying an approved request failed."""

    attempts: int

    error: str

    organization_id: UUID

    request_id: UUID
