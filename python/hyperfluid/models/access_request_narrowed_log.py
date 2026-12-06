# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AccessRequestNarrowedLog(BaseModel):
    """An approver approved a request for less than was asked (ADR-0077 cycle 2,
    D-C2-3). The value now applied is the narrower one; the approvals given for
    the wider ask stopped counting and moved to the record of invalidated
    approvals, and the narrowing approver's is the first for the narrower value.
    The approver's comment is free text and is not copied here."""

    approvals: int

    asked_summary: str
    """What was asked, in one line."""

    cleared_approval_ids: list[UUID]
    """Ids of the approvals that stopped counting."""

    narrowed_by: UUID
    """`users.id` of the approver who narrowed it."""

    narrowed_summary: str
    """What is applied now, in one line."""

    organization_id: UUID

    request_id: UUID

    required_approvals: int
