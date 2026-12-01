# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AccessRequestCancelledLog(BaseModel):
    """The requester withdrew an open request."""

    organization_id: UUID

    request_id: UUID

    requester_id: UUID
