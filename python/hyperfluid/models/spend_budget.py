# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .budget_author import BudgetAuthor
    from .spend_window import SpendWindow


@dataclasses.dataclass(kw_only=True)
class SpendBudget(BaseModel):
    """One ceiling."""

    created_at: datetime

    id: UUID

    limit_micro_credits: int

    organization_id: UUID

    set_by: BudgetAuthor

    updated_at: datetime

    window: SpendWindow

    api_key_id: UUID | None = None
    """`None` for the organization-wide ceiling."""
