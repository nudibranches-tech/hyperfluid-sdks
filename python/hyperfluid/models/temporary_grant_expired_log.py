# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TemporaryGrantExpiredLog(BaseModel):
    """A temporary grant reached its end and was deleted. Enforcement stopped at
    `expired_at` whether or not this record exists: every reader ignores an
    expired row."""

    expired_at: datetime

    grant_id: UUID

    organization_id: UUID

    principal_id: UUID

    principal_type: str

    permission_key: str | None = None

    request_id: UUID | None = None
    """The request that produced the grant, when it still exists."""

    role_id: UUID | None = None

    scope_path: str | None = None
