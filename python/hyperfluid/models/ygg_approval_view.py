# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class YggApprovalView(BaseModel):
    """A rule approval given on a Change (slice S7): the rule at its version, on the version's subject."""

    approved_at: datetime

    approver_id: UUID

    approver_name: str

    counts: bool
    """The rule is still at that version, the subject is the version's current one, and the
    approver is still who the rule names; otherwise the approval is void."""

    rule_id: UUID

    rule_version: int

    subject_hash: str

    reason: str | None = None
    """Why the rule asks, while the Change still needs it."""
