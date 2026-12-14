# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PlaceModelView(BaseModel):
    """What a place's model key is: its purpose, its model, its budget (in credits) and what it
    spent this month when the gateway says it."""

    budget_credits: float | None = None
    """The monthly ceiling, in platform credits (1 credit = 1 USD of upstream cost)."""

    model: str | None = None

    purpose: str | None = None

    spent_credits: float | None = None
    """Spent this month, in credits, as the gateway last said; absent when unread."""
