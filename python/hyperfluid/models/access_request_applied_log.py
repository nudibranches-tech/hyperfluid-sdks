# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AccessRequestAppliedLog(BaseModel):
    """An approved request was applied."""

    already_held: bool
    """An equal permanent allow was already in place, so nothing was written."""

    organization_id: UUID

    request_id: UUID

    grant_expires_at: datetime | None = None
    """When a temporary grant ends; absent for a permanent one."""

    grant_id: UUID | None = None
    """The `grants` row written; absent when `already_held`."""
