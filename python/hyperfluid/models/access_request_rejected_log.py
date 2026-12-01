# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AccessRequestRejectedLog(BaseModel):
    """A request was rejected."""

    decided_by: str
    """`user:<users.id>`, `system` or `platform:`."""

    organization_id: UUID

    request_id: UUID
