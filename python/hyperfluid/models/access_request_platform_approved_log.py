# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AccessRequestPlatformApprovedLog(BaseModel):
    """A platform admin approved an escalated request. The platform realm has no
    `users` row, so the decision is named by its `platform:` subject."""

    decided_by: str
    """`platform:`."""

    organization_id: UUID

    request_id: UUID
