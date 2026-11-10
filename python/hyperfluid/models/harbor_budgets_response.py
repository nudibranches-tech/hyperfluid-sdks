# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .harbor_budget_response import HarborBudgetResponse


@dataclasses.dataclass(kw_only=True)
class HarborBudgetsResponse(BaseModel):
    """The `HarborBudgetsResponse` object."""

    budgets: list[HarborBudgetResponse]
