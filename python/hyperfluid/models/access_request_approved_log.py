# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AccessRequestApprovedLog(BaseModel):
    """One approver approved a request. `approvals` of `required_approvals` are in."""

    approvals: int

    approver_id: UUID
    """`users.id` of the approver."""

    organization_id: UUID

    request_id: UUID

    required_approvals: int
