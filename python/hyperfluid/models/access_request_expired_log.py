# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AccessRequestExpiredLog(BaseModel):
    """An open request passed its deadline without a decision."""

    organization_id: UUID

    request_id: UUID
