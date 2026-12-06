# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class QuotaTemporaryRaiseRevertedLog(BaseModel):
    """The job ended a time-limited quota raise (ADR-0077 cycle 2, D-C2-11).
    `outcome` is `reverted` when the limit went back to what it was, `settled`
    when it already was, `needs_review` when someone changed it in the meantime
    (nothing was written; a platform administrator decides)."""

    field: str
    """The limit, by its name in the organization's custom limits."""

    organization_id: UUID

    outcome: str

    raised_to: int

    request_id: UUID

    reverted_to: int | None = None
    """The override it goes back to; absent when it had none (the plan applies)."""
