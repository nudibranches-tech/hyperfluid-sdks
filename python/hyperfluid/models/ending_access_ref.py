# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class EndingAccessRef(BaseModel):
    """An access that ends soon, by a request of the caller."""

    ends_at: datetime

    label_key: str
    """What the console labels the row with: the permission key, or
    `role:<role id>` for a role."""

    request_id: UUID
    """The request that wrote the access."""

    scope_path: str
    """The scope the access is limited to; `*` for the whole organization."""
