# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .invalidation_reason import InvalidationReason


@dataclasses.dataclass(kw_only=True)
class InvalidatedApprovalView(BaseModel):
    """An approval that stopped counting, kept in the record of the request."""

    approved_at: datetime

    display: str
    """The name the approver had, never an address."""

    id: UUID
    """The id the approval had while it counted."""

    invalidated_at: datetime

    reason: InvalidationReason

    approver_id: UUID | None = None
    """The approver; absent once their account is gone."""
