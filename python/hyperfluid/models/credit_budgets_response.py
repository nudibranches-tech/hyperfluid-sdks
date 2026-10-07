# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .spend_budget import SpendBudget


@dataclasses.dataclass(kw_only=True)
class CreditBudgetsResponse(BaseModel):
    """The `CreditBudgetsResponse` object."""

    budgets: list[SpendBudget]
