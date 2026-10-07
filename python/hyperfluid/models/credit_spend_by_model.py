# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CreditSpendByModel(BaseModel):
    """Consumption grouped by model, for the credits panel."""

    calls: int

    model_id: str

    spent_micro_credits: int
