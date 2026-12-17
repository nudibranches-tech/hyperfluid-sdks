# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .budget_window import BudgetWindow


@dataclasses.dataclass(kw_only=True)
class SelfLimit(BaseModel):
    """A stored self-limit, with the most it may be raised to."""

    budget_window: BudgetWindow

    limit_tokens: int

    scope: str

    api_key_id: UUID | None = None

    ceiling_tokens: int | None = None
    """The highest value the contract (the plan, or a cap the platform set on
    this target) lets the organization set. Absent: no ceiling."""

    harbor_id: UUID | None = None

    model: str | None = None

    principal_id: UUID | None = None
