# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AccessRequestApprovalInvalidatedLog(BaseModel):
    """A recorded approval failed the eligibility re-check (the approver lost the
    access they were approving with, or left the organization), so it stopped
    counting, moved to the record of invalidated approvals, and the request went
    back to `pending`."""

    approver_id: UUID

    organization_id: UUID

    request_id: UUID

    stage: str
    """`at_decision` or `at_apply`: which re-check caught it."""
