# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CreditBalance(BaseModel):
    """What an organization holds right now."""

    balance_micro_credits: int
    """May be negative: calls settle after admission, and a settlement refused
    for want of balance would be a debit we simply lost. The gateway refuses
    at zero; the ledger records what actually happened."""

    lifetime_granted_micro_credits: int

    organization_id: UUID

    updated_at: datetime
